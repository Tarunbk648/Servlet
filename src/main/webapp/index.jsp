<!doctype html>
<html>
   <head>
      <title> Hotel-Reservation </title>
     </head>
<body>
   <form>
       <label>Name: </label><input type="text" placeholder="Enter your name"></input>
       <label>Email: </label><input type="email" placeholder="Enter your email"></input>
       <label>Password: </label><input type="password" placeholder="Enter the user password"></input>
       <label>Address: </label><input type="Address" placeholder="Enter the address"></input>
       <a href="access" style="text-decoration:none;"><button type="button">Go to Access Page </button>
       </a>
   </form>
</body>
</html>



FLOW CHAT
             CLICK
index.jsp  ───────────→  /access
                           ↓
                  AccessPageServlet
                           ↓
                    AccessPage.jsp

