import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function Register() {

    const navigate = useNavigate();

    const [fullName, setFullName] = useState("");

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const handleRegister = async () => {

        try {

            await API.post(

                "/auth/register",

                {
                    fullName,
                    email,
                    password,
                    phone: "9999999999",
                    role: "CUSTOMER"
                }
            );

            alert("Registration Successful");

            navigate("/login");

        } catch (error) {

            alert("Registration Failed");
        }
    }

    return (

        <div className="flex items-center justify-center h-screen">

            <div className="border p-8 rounded w-96">

                <h1 className="text-2xl font-bold mb-4">

                    Register

                </h1>

                <input
                    type="text"
                    placeholder="Full Name"
                    className="border p-2 w-full mb-4"
                    onChange={(e) =>
                        setFullName(e.target.value)
                    }
                />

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
                    onClick={handleRegister}
                    className="bg-black text-white px-4 py-2 w-full"
                >

                    Register

                </button>

            </div>

        </div>
    )
}

export default Register