import { useState } from "react";

export default function CustomerForm() {
  const [formData, setFormData] = useState({
    fname: "",
    mname: "",
    lname: "",
    email: "",
    password: "",
    age: ""
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const response = await fetch("http://localhost:8080/api/customer/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(formData),
      });

      if (!response.ok) {
        throw new Error("Failed to add customer");
      }

      const result = await response.json();
      console.log("Customer added:", result);
      alert("Customer added successfully!");

    } catch (err) {
      console.error(err);
      alert("Error adding customer");
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <input name="fname" placeholder="First Name" onChange={handleChange} />
      <input name="mname" placeholder="Middle Name" onChange={handleChange} />
      <input name="lname" placeholder="Last Name" onChange={handleChange} />
      <input name="email" placeholder="Email" onChange={handleChange} />
      <input type="password" name="password" placeholder="Password" onChange={handleChange} />
      <input type="number" name="age" placeholder="Age" onChange={handleChange} />

      <button type="submit">Add Customer</button>
    </form>
  );
}
