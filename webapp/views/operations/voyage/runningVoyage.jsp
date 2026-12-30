<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@500;700&display=swap" rel="stylesheet">
<head>
    <title>Voyage Schedule</title>
    <style>
        body, html {
            margin: 0;
            padding: 0;
            height: 100%;
            font-family: 'Montserrat', sans-serif;
            overflow: hidden;
        }

        .app-header, .app-aside {
            display: none;
        }

        .app-header-fixed {
            padding-top: 0;
        }

        .container {
            display: flex;
            flex-direction: column;
            height: 100vh;
            width: 100vw;
            padding: 0;
        }

        .header {
            background-color: #000033;
            color: white;
            padding: 10px;
            text-align: center;
        }

        .date-time {
            background-color: white;
            color: black;
            padding: 8px 20px;
            border-radius: 8px;
            font-weight: bold;
            font-size: 18px;
            display: inline-block;
            animation: pulse 1s infinite;
            font-family: 'Montserrat', sans-serif;
        }

        @keyframes pulse {
            0% { box-shadow: 0 0 0 0 rgba(255, 255, 0, 0.7); }
            70% { box-shadow: 0 0 0 10px rgba(255, 255, 0, 0); }
            100% { box-shadow: 0 0 0 0 rgba(255, 255, 0, 0); }
        }

        .table-container {
            flex: 1;
            background-color: #f2f6fa;
            position: relative;
            height: 100vh;
            width: 100vw;
        }

        /* .table-scroll-container {
            height: 100%;
            overflow: hidden;
        } */

        /* .table-scroll-container:hover {
            overflow-y: auto;
        } */
        
        .table-scroll-container {
		    height: 100%;
		    overflow-y: scroll;
		    scrollbar-width: none;
		    -ms-overflow-style: none;
		}
		.table-scroll-container::-webkit-scrollbar {
		    display: none;
		}

        table {
            width: 100%;
            border-collapse: collapse;
        }

        thead {
            background-color: white;
            font-weight: bold;
            position: sticky;
            top: 0;
            z-index: 1;
        }

        th {
            padding: 10px;
            text-align: left;
            color: black;
            font-family: 'Montserrat', sans-serif;
        }

        td {
            padding: 10px;
            text-align: left;
            color: white;
            font-family: 'Montserrat', sans-serif;
        }

        tbody tr {
            transition: background-color 0.3s;
            height: 65px;
        }

        tbody tr:hover {
            background-color: black !important;
            cursor: pointer;
        }

        tbody tr:nth-child(even) {
            background-color: #0066cc;
        }

        tbody tr:nth-child(odd) {
            background-color: #001f3f;
        }

        /* Padding at bottom so last row never hides */
        #voyageData::after {
            content: "";
            display: block;
            height: 100px;
        }
        
        #loading-bar-spinner {
        	visibility: hidden;
        }
    </style>
</head>
<body>
    <div class="container" ng-controller="runningVoyageCtrl">
        <div class="header">
            <span id="liveDateTime" class="date-time">Loading...</span>
        </div>

        <div class="table-container">
            <div class="table-scroll-container" id="scrollContainer">
                <table>
                    <thead>
                        <tr>
                            <th>VESSEL</th>
                            <th>VOYAGE</th>
                            <th style="text-align: center;">CURRENT POSITION</th>
                            <th>SECTOR</th>
                            <th>SCHEDULE START DATE</th>
                            <th>SCHEDULE END DATE</th>
                            <th>START PORT</th>
                            <th>END PORT</th>
                        </tr>
                    </thead>
                    <tbody id="voyageData">
                        <!-- Populated by JS -->
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
