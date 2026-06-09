import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import API from "../services/api";

function RestaurantMeals() {

    const { restaurantId } = useParams();

    const [meals, setMeals] = useState([]);

    useEffect(() => {

        fetchMeals();

    }, []);

    const fetchMeals = async () => {

        try {

            const response = await API.get(

                `/meals/restaurant/${restaurantId}`
            );

            setMeals(response.data);

        } catch (error) {

            console.log(error);
        }
    }

    const placeOrder = async (mealId) => {

        try {

            await API.post(

                "/orders",

                {
                    mealId,
                    quantity: 1
                }
            );

            alert("Order placed successfully");

        } catch (error) {

            alert("Please login first");
        }
    }

    return (

        <div className="p-8">

            <h1 className="text-3xl font-bold mb-6">

                Meals

            </h1>

            <div className="grid grid-cols-3 gap-4">

                {meals.map((meal) => (

                    <div
                        key={meal.id}
                        className="border p-4 rounded"
                    >

                        <h2 className="text-xl font-bold">

                            {meal.name}

                        </h2>

                        <p>{meal.description}</p>

                        <p>₹ {meal.price}</p>

                        <p>{meal.category}</p>

                        <button
                            onClick={() =>
                                placeOrder(meal.id)
                            }
                            className="bg-black text-white px-4 py-2 mt-4"
                        >

                            Order

                        </button>

                    </div>
                ))}
            </div>

        </div>
    )
}

export default RestaurantMeals