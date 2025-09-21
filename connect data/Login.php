<?php
    $con = mysqli_connect("loclhost", "id8271767_zubairtipu", "zubair", "id8271767_recipesdiry");
    
    $username = $_POST["username"];
    $password = $_POST["password"];
    
    $statement = mysqli_query($con, "SELECT * FROM user WHERE username = ? AND password = ?");
    mysqli_stmt_bind_param($statement, "ss", $username, $password);
    mysqli_stmt_execute($statement);
    
    mysqli_stmt_store_result($statement);
    mysqli_stmt_bind_result($statement, $id, $username, $email, $password, $password,$gender,$city);
    
    $response = array();
    $response["success"] = false;  
    
    while(mysqli_stmt_fetch($statement)){
        $response["success"] = true;  
        $response["username"] = $namename;
        $response["email"] = $email;
        $response["password"] = $password;
        $response["gender"] = $gender;
        $response["city"] = $city;
    }
    
    echo json_encode($response);
?>
