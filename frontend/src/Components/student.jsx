// Author: Rituraj Pal

import axios from 'axios';
import { useEffect, useState } from "react";

function Student() {

    // State variables
    const [studentid, setId] = useState('');
    const [studentname, setName] = useState("");
    const [studentaddress, setAddress] = useState("");
    const [mobile, setMobile] = useState("");
    const [students, setUsers] = useState([]);

    useEffect(() => {
        (async () => await Load())();
    }, []);

    async function Load() {
        try {
            const result = await axios.get("http://localhost:9090/api/rp/students/getAll");
            setUsers(result.data);
            console.log(result.data);
        } catch (err) {
            console.error("Error fetching students:", err);
        }
    }

    async function save(event) {
        event.preventDefault();
        try {
            await axios.post(
                "http://localhost:9090/api/rp/students/save",
                {
                    _name: studentname,
                    _address: studentaddress,
                    _mobile: mobile
                },
                { headers: { "Content-Type": "application/json" } }
            );
            alert("Student Registration Successfully");
            clearForm();
            Load();
        } catch (err) {
            alert("User Registration Failed");
            console.error(err);
        }
    }

    async function editStudent(student) {
        setName(student._name);
        setAddress(student._address);
        setMobile(student._mobile);
        setId(student._id);
    }

    async function DeleteStudent(studentid) {
        try {
            await axios.delete(`http://localhost:9090/api/rp/students/delete/${studentid}`);
            alert("Student deleted Successfully");
            Load();
        } catch (err) {
            console.error("Error deleting student:", err);
        }
    }

    async function update(event) {
        event.preventDefault();
        try {
            await axios.put(
                `http://localhost:9090/api/rp/students/edit/${studentid}`,
                {
                    _name: studentname,
                    _address: studentaddress,
                    _mobile: mobile
                }
            );
            alert("Account Details Updated!");
            clearForm();
            Load();
        } catch (err) {
            alert("Student Update Failed");
            console.error(err);
        }
    }

    function clearForm() {
        setId("");
        setName("");
        setAddress("");
        setMobile("");
    }

    // UI
    return (
        <div>
            <center><h1>Student Details</h1></center>

            <hr />

            <div className="floatIt">
                <div className="container mt-4">
                    <form>
                        <div className="form-group">
                            <label>Student Name</label>
                            <input type="text" className="form-control" id="studentname"
                                value={studentname}
                                onChange={(e) => setName(e.target.value)} />
                        </div>

                        <div className="form-group">
                            <label>Student Address</label>
                            <input type="text" className="form-control" id="studentaddress"
                                value={studentaddress}
                                onChange={(e) => setAddress(e.target.value)} />
                        </div>

                        <div className="form-group">
                            <label>Mobile</label>
                            <input type="text" className="form-control" id="mobile"
                                value={mobile}
                                onChange={(e) => setMobile(e.target.value)} />
                        </div>

                        <div>
                            <button className="btn btn-primary mt-4" onClick={save}>Register</button> &nbsp;
                            <button className="btn btn-warning mt-4" onClick={update}>Update</button>
                        </div>
                    </form>
                </div>

                <center>
                    <table className="content-table" align="center">
                        <thead>
                            <tr>
                                <th>Student Name</th>
                                <th>Student Address</th>
                                <th>Student Mobile</th>
                                <th>Options</th>
                            </tr>
                        </thead>
                        <tbody>
                            {students.map(student => (
                                <tr key={student._id}>
                                    <td>{student._name}</td>
                                    <td>{student._address}</td>
                                    <td>{student._mobile}</td>
                                    <td>
                                        <button type="button" className="btn btn-warning"
                                            onClick={() => editStudent(student)}>Edit</button> &nbsp;
                                        <button type="button" className="btn btn-danger"
                                            onClick={() => DeleteStudent(student._id)}>Delete</button>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </center>
            </div>
        </div>
    );
}

export default Student;
