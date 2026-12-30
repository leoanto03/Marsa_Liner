<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<style>
    /* --- GENERAL PAGE STYLES --- */
    body {
        font-family: Calibri, Arial, sans-serif;
        background-color: #525659;
        margin: 0;
        padding: 0;
    }

    /* --- THE A4 PAPER CONTAINER --- */
    .page-container {
        width: 210mm;
        height: 297mm;
        background-color: white;
        margin: 30px auto;
        padding: 10mm 20mm;
        position: relative;
        box-shadow: 0 0 15px rgba(0,0,0,0.3);
        color: #000;
        font-size: 11pt;
        line-height: 1.3;
        box-sizing: border-box;
    }

    /* --- WATERMARK BACKGROUND --- */
    .watermark-bg {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        width: 70%;
        opacity: 0.08;
        z-index: 0;
        pointer-events: none;
    }

    .content-layer {
        position: relative;
        z-index: 1;
        height: 100%;
    }

    /* --- HEADER --- */
    .header-section {
        text-align: center;
        margin-bottom: 5px;
    }
    .header-logo {
        height: 60px;
        width: auto;
        display: block;
        margin: 0 auto;
    }
    
    .header-separator {
        border-bottom: 1px dashed #000;
        margin-bottom: 25px;
        width: 100%;
        display: block;
    }

    /* --- DETAILS (Date, To) --- */
    .info-row {
        display: flex;
        align-items: flex-start;
        margin-bottom: 10px;
    }
    .info-label {
        width: 50px;
        font-weight: bold;
    }
    .highlight-box {
/*         background-color: #ffff00; */
        color: black;
        font-weight: bold;
        padding: 0 2px;
    }

    /* --- CONTENT --- */
    .subject-line {
        margin-top: 20px;
        margin-bottom: 15px;
        font-weight: bold;
    }
    p {
        text-align: justify;
        margin-bottom: 10px;
        margin-top: 0;
    }
    ol.terms-list {
        padding-left: 35px;
        margin-top: 5px;
    }
    ol.terms-list li {
        margin-bottom: 8px;
        text-align: justify;
        padding-left: 5px;
    }

    /* --- SIGNATURE --- */
    .signature-section {
        margin-top: 30px;
    }
    .sig-block {
        margin-bottom: 2px;
    }

    /* --- FOOTER STYLES (UPDATED) --- */
    .footer-wrapper {
        position: absolute;
        bottom: 10mm;
        left: 0;
        width: 100%;
        padding: 0 20mm; /* Match page margins */
        box-sizing: border-box;
        text-align: center;
    }

    /* 1. Dashed Line at top of footer */
    .footer-dashed-separator {
        border-top: 1px dashed #000;
        width: 100%;
        margin-bottom: 10px;
    }

    /* 2. Flex Container for Line - Text - Line */
    .footer-company-row {
        display: flex;
        align-items: center; /* Vertically center */
        justify-content: center;
        width: 100%;
        margin-bottom: 5px;
    }

    /* The Side Lines */
    .footer-side-line {
        height: 3px; /* Thick blue line */
        background-color: #1f497d; /* Marsa Blue */
        flex-grow: 1; /* Expands to fill space */
    }

    /* The Company Name in the middle */
    .footer-company-name {
        color: #1f497d;
        font-weight: bold;
        font-size: 12pt;
        padding: 0 15px; /* Space between text and lines */
        white-space: nowrap;
    }

    /* 3. Address Text */
    .footer-address {
        font-size: 8pt;
        color: #1f497d;
        font-weight: bold;
        line-height: 1.2;
    }

    /* --- BUTTONS --- */
    .action-bar {
        width: 210mm;
        margin: 20px auto 0;
        text-align: right;
    }
    .btn { padding: 10px 20px; border: none; cursor: pointer; color: white; border-radius: 4px; margin-left: 10px; }
    .btn-print { background-color: #1f497d; }
    .btn-back { background-color: #d9534f; }

    @media print {
        body { background-color: white; margin: 0; }
        .page-container { width: 100%; height: 100%; box-shadow: none; margin: 0; padding: 10mm 20mm; }
        .action-bar { display: none; }
        @page { margin: 0; size: A4; }
    }
</style>
</head>
<body>

    

    <div class="page-container">
        
        <!-- Watermark -->
        <img src="img/logo_large.png" class="watermark-bg" alt="">

        <div class="content-layer">
            
            <!-- HEADER -->
            <div class="header-section">
                <img src="img/marsalogo.png" alt="MARSALINER" class="header-logo">
            </div>

            <!-- Dashed Line under Header -->
            <div class="header-separator"></div>

            <!-- Date -->
            <div class="info-row">
                <div class="info-label">Date:</div>
                <div class="highlight-box">
                    {{currentDate | date:'dd/MM/yyyy'}}
                </div>
            </div>

            <!-- To Address -->
            <div class="info-row">
                <div class="info-label">To:</div>
                <div class="highlight-box">
                    {{agency.agentName}} - 	{{agency.agentAddress}}
                </div>
            </div>

            <br>
            <div style="font-weight: bold; color: #666;">Respected Sir,</div>

            <div class="subject-line">
                Ref: Appointment of General Agent – All Marsa Operated Vessels
            </div>

            <p>
                We, as the Operator of the vessels owned by MARSALINER, entering the ports of 
                <span class="highlight-box">{{agency.pol || '     '}}</span> for 
                loading/discharging containerized cargo, hereby confirm our compliance as follows:
            </p>

            <ol class="terms-list">
                <li>
                    All vessels of our fleet arriving at the discharge/loading ports in 
                    <span class="highlight-box">{{agency.pol || '     '}}</span> are maintained in 
                    accordance with the rules of their Classification Societies (members of the International 
                    Association of Classification Societies) and fully comply with applicable international 
                    and local maritime safety standards.
                </li>
                <li>
                    Each vessel in our fleet is duly listed under its respective Classification Society 
                    and remains in good standing in accordance with class requirements.
                </li>
                <li>
                    We hereby confirm that all our vessels are covered under Protection & Indemnity (P&I) 
                    insurance for maritime liabilities and claims.
                </li>
                <li>
                    The Agents are appointed to act as the General Agents for all such vessels from the time 
                    they enter the <span class="highlight-box">{{agency.pol || '     '}}</span> port limits 
                    until the time they depart upon completion of all port formalities. Their responsibilities 
                    include, but are not limited to, all commercial, operational, and husbanding activities 
                    in relation to the respective vessel calls.
                </li>
                <li>
                    This appointment shall be effective starting 
                    <span class="highlight-box">{{agency.fromDate | date:'dd/MM/yyyy'}}</span>.
                </li>
                <li>
                    All certificates and documents submitted are true and correct to the best of our knowledge and belief.
                </li>
                <li>
                    The relevant copies will be provided to the local port authorities through our appointed shipping agents.
                </li>
                <li>
                    Each vessel will retain onboard the originals of the statutory and insurance certificates for 
                    inspection by the port authority, coast guard, or other competent authorities if required.
                </li>
            </ol>

            <br>
            <p>Thank you for your kind cooperation.</p>
            <p>Yours faithfully,</p>

            <div class="signature-section">
                <div class="sig-block">
                    <span class="highlight-box">Name: {{agency.agentName}}</span>
                </div>
<!--                 <div class="sig-block"> -->
<!--                     <span class="highlight-box">Position: Authorized Signatory</span> -->
<!--                 </div> -->
            </div>

        </div> 

        <!-- FOOTER: EXACT MATCH TO WORD DOCUMENT -->
        <div class="footer-wrapper">
            
            <!-- 1. The Dashed Separator -->
            <div class="footer-dashed-separator"></div>
            
            <!-- 2. The Line - Name - Line Structure -->
            <div class="footer-company-row">
                <div class="footer-side-line"></div>
                <div class="footer-company-name">Marsa Liner Shipping LLC</div>
                <div class="footer-side-line"></div>
            </div>
            
            <!-- 3. Address -->
            <div class="footer-address">
                Business Bay – The Citadel Office Tower, 18<sup>th</sup> Floor Office No. 1810 P.O Box 123246, Dubai U.A.E<br>
                Tel. +971 4 834 6896, Email: enquiry@marsaocean.com
            </div>
        </div>

    </div>
<div class="action-bar ng-scope text-center">
        <button class="btn btn-back" ng-click="cancel()">Back</button>
        <button class="btn btn-print" ng-click="printDiv()">Print</button>
    </div>
</body>
</html>