<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Student Registration</title>


    <style>

        /* =========================
           RESET
        ========================= */

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }


        /* =========================
           BODY
        ========================= */

        body {

            min-height: 100vh;

            display: flex;

            justify-content: center;

            align-items: center;

            font-family: Arial, Helvetica, sans-serif;

            background:
                linear-gradient(
                    135deg,
                    #667eea,
                    #764ba2
                );

            padding: 20px;
        }


        /* =========================
           REGISTRATION CARD
        ========================= */

        .registration-card {

            width: 450px;

            background: rgba(255, 255, 255, 0.95);

            padding: 35px;

            border-radius: 20px;

            box-shadow:
                0 20px 50px rgba(0, 0, 0, 0.25);

            backdrop-filter: blur(10px);
        }


        /* =========================
           HEADER
        ========================= */

        .header {

            text-align: center;

            margin-bottom: 30px;
        }


        .header .icon {

            width: 70px;

            height: 70px;

            margin: auto;

            display: flex;

            justify-content: center;

            align-items: center;

            border-radius: 50%;

            background:
                linear-gradient(
                    135deg,
                    #667eea,
                    #764ba2
                );

            color: white;

            font-size: 30px;

            margin-bottom: 15px;
        }


        .header h1 {

            color: #222;

            font-size: 28px;

            margin-bottom: 8px;
        }


        .header p {

            color: #777;

            font-size: 14px;
        }


        /* =========================
           FORM
        ========================= */

        .form-group {

            margin-bottom: 20px;
        }


        .form-group label {

            display: block;

            margin-bottom: 8px;

            font-size: 14px;

            font-weight: bold;

            color: #333;
        }


        .form-group input,

        .form-group textarea {

            width: 100%;

            padding: 13px 15px;

            border: 1px solid #ddd;

            border-radius: 10px;

            font-size: 14px;

            outline: none;

            transition: 0.3s;

            background: #fafafa;
        }


        .form-group input {

            height: 48px;
        }


        .form-group textarea {

            height: 90px;

            resize: none;
        }


        /* =========================
           INPUT FOCUS
        ========================= */

        .form-group input:focus,

        .form-group textarea:focus {

            border-color: #667eea;

            background: white;

            box-shadow:
                0 0 0 3px rgba(102, 126, 234, 0.12);
        }


        /* =========================
           REGISTER BUTTON
        ========================= */

        .register-btn {

            width: 100%;

            height: 50px;

            border: none;

            border-radius: 10px;

            background:
                linear-gradient(
                    135deg,
                    #667eea,
                    #764ba2
                );

            color: white;

            font-size: 16px;

            font-weight: bold;

            cursor: pointer;

            transition: 0.3s;

            margin-top: 5px;
        }


        .register-btn:hover {

            transform: translateY(-2px);

            box-shadow:
                0 8px 20px rgba(102, 126, 234, 0.35);
        }


        .register-btn:active {

            transform: translateY(0);
        }


        /* =========================
           LOGIN TEXT
        ========================= */

        .login-text {

            text-align: center;

            margin-top: 22px;

            font-size: 14px;

            color: #777;
        }


        .login-text a {

            color: #667eea;

            text-decoration: none;

            font-weight: bold;
        }


        .login-text a:hover {

            text-decoration: underline;
        }


        /* =========================
           MOBILE
        ========================= */

        @media (max-width: 500px) {

            body {

                padding: 15px;
            }

            .registration-card {

                width: 100%;

                padding: 25px;

                border-radius: 15px;
            }

            .header h1 {

                font-size: 24px;
            }

        }

    </style>

</head>


<body>


    <!-- =========================
         REGISTRATION CARD
    ========================= -->

    <div class="registration-card">


        <!-- HEADER -->

        <div class="header">

            <div class="icon">
                🎓
            </div>

            <h1>
                Student Registration
            </h1>

            <p>
                Create your student account
            </p>

        </div>


        <!-- FORM -->

        <form action="register" method="post">


            <!-- STUDENT ID -->

            <div class="form-group">

                <label for="studentId">
                    Student ID
                </label>

                <input
                    type="number"
                    id="studentId"
                    name="Student_id"
                    placeholder="Enter your student ID"
                    required>

            </div>


            <!-- STUDENT NAME -->

            <div class="form-group">

                <label for="studentName">
                    Student Name
                </label>

                <input
                    type="text"
                    id="studentName"
                    name="Student_Name"
                    placeholder="Enter your full name"
                    required>

            </div>


            <!-- STUDENT EMAIL -->

            <div class="form-group">

                <label for="studentEmail">
                    Student Email
                </label>

                <input
                    type="email"
                    id="studentEmail"
                    name="Student_Email"
                    placeholder="Enter your email address"
                    required>

            </div>


            <!-- STUDENT PASSWORD -->

            <div class="form-group">

                <label for="studentPassword">
                    Student Password
                </label>

                <input
                    type="password"
                    id="studentPassword"
                    name="Student_Password"
                    placeholder="Create a password"
                    required>

            </div>


            <!-- STUDENT ADDRESS -->

            <div class="form-group">

                <label for="studentAddress">
                    Student Address
                </label>

                <textarea
                    id="studentAddress"
                    name="Student_Address"
                    placeholder="Enter your complete address"
                    required></textarea>

            </div>


            <!-- REGISTER BUTTON -->

            <button
                type="submit"
                class="register-btn">

                Create Account

            </button>


        </form>

    </div>


</body>

</html>