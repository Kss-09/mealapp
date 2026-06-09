import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function Login() {

    const navigate = useNavigate();

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const handleLogin = async () => {

        try {

            const response = await API.post(

                "/auth/login",

                {
                    email,
                    password
                }
            );

            localStorage.setItem(

                "token",

                response.data.token
            );

            alert("Login Successful");

            navigate("/");

        } catch (error) {

            alert("Invalid credentials");
        }
    }

    return (

        <div className="flex items-center justify-center h-screen">

            <div className="border p-8 rounded w-96">

                <h1 className="text-2xl font-bold mb-4">

                    Login

                </h1>

                <input
                    type="email"
                    placeholder="Email"
                    className="border p-2 w-full mb-4"
                    onChange={(e) =>
                        setEmail(e.target.value)
                    }
                />

                <input
                    type="password"
                    placeholder="Password"
                    className="border p-2 w-full mb-4"
                    onChange={(e) =>
                        setPassword(e.target.value)
                    }
                />

                <button
                    onClick={handleLogin}
                    className="bg-black text-white px-4 py-2 w-full"
                >

                    Login

                </button>

            </div>

        </div>
    )
}

export default Login