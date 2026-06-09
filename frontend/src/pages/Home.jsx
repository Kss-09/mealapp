import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import API from "../services/api";

function Home() {

    const [restaurants, setRestaurants] = useState([]);

    const fetchRestaurants = async () => {

        try {

            const response = await API.get(
                "/restaurants"
            );

            setRestaurants(response.data);

        } catch (error) {

            console.log(error);
        }
    };

    useEffect(() => {

        const loadRestaurants = async () => {
            await fetchRestaurants();
        };
        loadRestaurants();
    }, []);

    return (

        <div className="p-8 bg-gray-100 min-h-screen">

            <h1 className="text-3xl font-bold mb-6">

                Restaurants

            </h1>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-6">

                {restaurants.map((restaurant) => (

                    <div
                        key={restaurant.id}
                        className="bg-white shadow-md rounded p-4"
                    >

                        <h2 className="text-xl font-bold mb-2">

                            {restaurant.restaurantName}

                        </h2>

                        <p className="mb-2">

                            {restaurant.description}

                        </p>

                        <p className="mb-4 text-gray-600">

                            {restaurant.cuisineType}

                        </p>

                        <Link
                            to={`/restaurant/${restaurant.id}`}
                        >

                            <button
                                className="bg-black text-white px-4 py-2 rounded"
                            >

                                View Meals

                            </button>

                        </Link>

                    </div>
                ))}
            </div>

        </div>
    );
}

export default Home;