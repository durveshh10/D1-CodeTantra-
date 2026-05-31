from flask import Flask, render_template_string, request, redirect, session
from flask_socketio import SocketIO, emit, join_room, leave_room
import random

app = Flask(__name__)
app.config['SECRET_KEY'] = 'secret'
socketio = SocketIO(app)

waiting_users = []
user_room = {}

# ---------------- LOGIN PAGE ---------------- #

@app.route("/", methods=["GET", "POST"])
def login():
    if request.method == "POST":
        email = request.form.get("email")

        if not email.endswith("@paruluniversity.ac.in"):
            return render_template_string(login_html, error="Only Parul email allowed!")

        session["user"] = email
        return redirect("/chat")

    return render_template_string(login_html)

# ---------------- CHAT PAGE ---------------- #

@app.route("/chat")
def chat():
    if "user" not in session:
        return redirect("/")

    return render_template_string(chat_html)

@app.route("/logout")
def logout():
    session.clear()
    return redirect("/")

# ---------------- SOCKET EVENTS ---------------- #

@socketio.on("find")
def find_partner():
    sid = request.sid

    if sid in user_room:
        return

    if waiting_users:
        partner = waiting_users.pop(0)
        room = str(random.randint(1000,9999))

        join_room(room)
        socketio.server.enter_room(partner, room)

        user_room[sid] = room
        user_room[partner] = room

        emit("matched", {"room": room})
        socketio.emit("matched", {"room": room}, room=room)
    else:
        waiting_users.append(sid)

@socketio.on("message")
def handle_message(data):
    room = user_room.get(request.sid)
    if room:
        socketio.emit("message", data["msg"], room=room)

@socketio.on("skip")
def skip():
    sid = request.sid
    room = user_room.get(sid)

    if room:
        socketio.emit("partner_left", room=room)

        for user in list(user_room):
            if user_room[user] == room:
                del user_room[user]

@socketio.on("disconnect")
def disconnect():
    sid = request.sid

    if sid in waiting_users:
        waiting_users.remove(sid)

    room = user_room.get(sid)
    if room:
        socketio.emit("partner_left", room=room)

        for user in list(user_room):
            if user_room[user] == room:
                del user_room[user]

# ---------------- HTML ---------------- #

login_html = """
<!DOCTYPE html>
<html>
<head>
<title>PUmates Login</title>
<style>
body{
    font-family:Arial;
    background:#111;
    color:white;
    text-align:center;
    margin-top:150px;
}
input{
    padding:10px;
    width:300px;
    border-radius:20px;
    border:none;
}
button{
    padding:10px 20px;
    border:none;
    border-radius:20px;
    background:#ff4e8b;
    color:white;
    cursor:pointer;
}
.error{
    color:red;
}
</style>
</head>
<body>

<h1>PUmates 💜</h1>

{% if error %}
<p class="error">{{error}}</p>
{% endif %}

<form method="POST">
<input name="email" placeholder="yourid@paruluniversity.ac.in" required><br><br>
<button type="submit">Start Chat</button>
</form>

</body>
</html>
"""

chat_html = """
<!DOCTYPE html>
<html>
<head>
<title>PUmates Chat</title>
<style>
body{
    margin:0;
    font-family:Arial;
    background:linear-gradient(135deg,#141E30,#243B55);
    color:white;
    text-align:center;
}
video{
    width:350px;
    height:250px;
    background:black;
    border-radius:10px;
    margin:10px;
}
#chat{
    height:200px;
    background:#1e1e1e;
    margin:20px;
    overflow:auto;
    padding:10px;
    border-radius:10px;
}
input{
    padding:10px;
    width:50%;
    border-radius:20px;
    border:none;
}
button{
    padding:10px 20px;
    border:none;
    border-radius:20px;
    background:#ff4e8b;
    color:white;
    cursor:pointer;
}
</style>
</head>
<body>

<h1>PUmates 💜</h1>
<p id="status">Searching...</p>

<video id="localVideo" autoplay muted></video>
<video id="remoteVideo" autoplay></video>

<div id="chat"></div>

<input id="msg" placeholder="Type message...">
<button onclick="sendMsg()">Send</button>
<button onclick="skip()">Skip</button>
<button onclick="logout()">Logout</button>

<script src="https://cdnjs.cloudflare.com/ajax/libs/socket.io/4.0.1/socket.io.js"></script>
<script>
var socket = io();
var room = null;

socket.on("connect", function(){
    socket.emit("find");
});

socket.on("matched", function(data){
    room = data.room;
    document.getElementById("status").innerText="Connected!";
});

socket.on("message", function(msg){
    addMsg("Stranger: " + msg);
});

socket.on("partner_left", function(){
    document.getElementById("status").innerText="Stranger left. Searching...";
    room=null;
    setTimeout(()=>socket.emit("find"),1500);
});

function sendMsg(){
    let msg=document.getElementById("msg").value;
    if(msg.trim()!=""){
        socket.emit("message",{msg:msg});
        addMsg("You: "+msg);
        document.getElementById("msg").value="";
    }
}

function skip(){
    socket.emit("skip");
    document.getElementById("chat").innerHTML="";
}

function logout(){
    window.location="/logout";
}

function addMsg(text){
    let div=document.createElement("div");
    div.innerText=text;
    document.getElementById("chat").appendChild(div);
}

navigator.mediaDevices.getUserMedia({video:true})
.then(stream=>{
    document.getElementById("localVideo").srcObject=stream;
});
</script>

</body>
</html>
"""

if __name__ == "__main__":
    socketio.run(app, debug=True)