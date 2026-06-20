import { useState } from "react";

function AddBook() {
    const [book, setBook] = useState({
        title: "",
        author: "",
        price: ""
    });

    const handleChange = (e) => {
        setBook({
            ...book,
            [e.target.name]: e.target.value
        });
    };

    const saveBook = async (e) => {
        e.preventDefault();

        try {
            const response = await fetch("http://localhost:8080/books", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(book)
            });

            if (response.ok) {
                alert("Book Added Successfully!");

                setBook({
                    title: "",
                    author: "",
                    price: ""
                });
            } else {
                alert("Failed to add book");
            }
        } catch (error) {
            console.error(error);
            alert("Error connecting to server");
        }
    };

    return (
        <div>
            <h2>Add Book</h2>

            <form onSubmit={saveBook}>
                <input
                    type="text"
                    name="title"
                    placeholder="Book Title"
                    value={book.title}
                    onChange={handleChange}
                />
                <br /><br />

                <input
                    type="text"
                    name="author"
                    placeholder="Author Name"
                    value={book.author}
                    onChange={handleChange}
                />
                <br /><br />

                <input
                    type="number"
                    name="price"
                    placeholder="Price"
                    value={book.price}
                    onChange={handleChange}
                />
                <br /><br />

                <button type="submit">Save Book</button>
            </form>
        </div>
    );
}

export default AddBook;