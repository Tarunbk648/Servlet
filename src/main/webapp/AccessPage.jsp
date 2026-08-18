<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Real Estate</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            width: 100%;
            min-height: 100vh;

            background-color: #111;

            font-family: Arial, Helvetica, sans-serif;

            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            width: 100%;
            height: 100vh;

            position: relative;

            overflow: hidden;
        }

        .container img {
            width: 100%;
            height: 100%;

            display: block;

            object-fit: cover;
            object-position: center;
        }

        /* SIGN UP BUTTON */

        .signup {
            position: absolute;

            bottom: 25px;
            left: 50%;

            transform: translateX(-50%);

            padding: 12px 35px;

            border: none;
            border-radius: 5px;

            background-color: white;
            color: #222;

            font-size: 15px;
            font-weight: bold;

            letter-spacing: 1px;

            cursor: pointer;

            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.5);

            transition: 0.3s;
        }

        .signup a {
            text-decoration: none;
            color: #222;
        }

        .signup:hover {
            background-color: #222;
        }

        .signup:hover a {
            color: white;
        }

        /* MOBILE */

        @media (max-width: 650px) {

            .container {
                width: 95%;
                height: auto;

                aspect-ratio: 624 / 352;
            }

        }

    </style>
</head>

<body>

    <div class="container">

        <!-- Your attached image -->
        <img src="RealEstate.jpg"
             alt="Real Estate">

        <!-- Sign Up Button -->
        <button class="signup"><a href="SignUp.jsp">Sign Up</a></button>
    </div>


    <script>

        function signUp() {
            alert("Sign Up button clicked!");
        }

    </script>

</body>

</html>