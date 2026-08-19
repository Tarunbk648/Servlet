<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Education Page</title>

    <!-- CSS INSIDE HTML -->
    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #5d8fee;
            min-height: 100vh;
        }

        .container {
            width: 100%;
            min-height: 100vh;

            display: flex;
            justify-content: center;
            align-items: center;

            position: relative;

            padding: 20px;
        }

        .image {
            width: 100%;
            max-width: 1536px;
            height: auto;

            display: block;
        }

        /* SIGN UP BUTTON */

        .signup {
            position: fixed;

            bottom: 30px;
            left: 50%;

            transform: translateX(-50%);

            background: #ffbf00;

            color: black;

            border: none;

            padding: 14px 35px;

            border-radius: 6px;

            font-size: 16px;

            font-weight: bold;

            cursor: pointer;

            box-shadow: 0 5px 15px rgba(0,0,0,0.3);

            transition: 0.3s;
        }

        .signup:hover {
            background: white;
            transform: translateX(-50%) scale(1.05);
        }

        .signup:active {
            transform: translateX(-50%) scale(0.95);
        }

        /* MOBILE */

        @media(max-width:600px) {

            .container {
                padding: 5px;
            }

            .signup {
                bottom: 15px;

                padding: 10px 25px;

                font-size: 13px;
            }

        }

    </style>

</head>


<body>

    <div class="container">

        <!-- YOUR IMAGE -->
        <img src="design.png"
             alt="Education Page"
             class="image">

        <!-- SIGN UP BUTTON -->
       <form action="RegistrationPage.jsp">
          <button type="submit" class="signup">SIGN UP</button>
      </form>

    </div>

</body>

</html>