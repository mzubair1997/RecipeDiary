<?php
    $con = mysqli_connect("loclhost", "id8271767_zubairtipu", "zubair", "id8271767_recipesdiry");
    
    $username = $_POST["username"];
    $email = $_POST["email"];
    $password = $_POST["password"];
    $phone= $_POST["phone"];
    $gender= $_POST["gender"];
    $city= $_POST["city"];

    $statement = mysqli_prepare($connect, "INSERT INTO user (username, email, password,phone,gender,city) VALUES (?, ?, ?, ?,?,?)");
    mysqli_stmt_bind_param($statement, "success", $username, $email,$password,$phone,$gender,$city);
    mysqli_stmt_execute($statement);
    
    $response = array();
    $response["success"] = true;  
    
    echo json_encode($response);
?>
