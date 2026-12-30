<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>BOXTIME 2004 Contract</title>
<style>
    /* --- RESET & BASICS --- */
    * { box-sizing: border-box; }
    body { 
        font-family: "Times New Roman", Times, serif; 
        background: #525659; /* Dark gray background for viewing */
        margin: 0; 
        padding: 20px; 
    }

    /* --- PAGE STRUCTURE (A4) --- */
    .page {
        width: 210mm; 
        min-height: 297mm; 
        background: white; 
        margin: 0 auto 30px; 
        padding: 10mm 15mm; /* Matching PDF margins */
        box-shadow: 0 0 15px rgba(0,0,0,0.5); 
        position: relative; 
        overflow: hidden;
        page-break-after: always;
    }
    .page:last-child { page-break-after: auto; }

    /* --- TYPOGRAPHY --- */
    h1 { text-align: center; font-size: 26pt; font-weight: 900; margin: 10px 0 0 0; letter-spacing: 1px; }
    h2 { text-align: center; font-size: 9pt; font-weight: bold; margin: 2px 0 15px 0; text-transform: uppercase; }
    .part-header { text-align: right; font-weight: bold; font-size: 10pt; margin-bottom: 5px; margin-top: -20px; }

    /* --- PART I: TABLE LAYOUT --- */
    table.boxtime-form {
        width: 100%;
        border-collapse: collapse;
        border: 2px solid black; /* Thick outer border */
        font-size: 8.5pt;
        table-layout: fixed;
    }
    
    table.boxtime-form td {
        border: 1px solid black;
        vertical-align: top;
        padding: 2px 4px;
        position: relative;
        height: 35px; /* Min height for rows */
    }

    /* Thick borders for specific sections to match PDF */
    .border-bottom-thick { border-bottom: 2px solid black !important; }
    .border-top-thick { border-top: 2px solid black !important; }
    
    /* Box Styles */
    .label {
        font-size: 6.5pt;
        display: block;
        margin-bottom: 1px;
        color: #000;
        text-align: start;
    }
    .content {
/*         font-weight: bold; */
        font-size: 9pt;
        color: #000;
        line-height: 1.1;
        display: block;
        min-height: 1em;
    }
    .fine-print {
        font-size: 6.5pt;
        font-style: italic;
        margin-top: 2px;
    }
    .center-text { text-align: center; }

    /* Signature Box */
    .agreement {
        font-size: 8pt;
        text-align: justify;
        margin: 10px 0 20px 0;
        line-height: 1.25;
    }
    .sig-table {
        width: 100%;
        border: 2px solid black;
        border-collapse: collapse;
        margin-top: 10px;
    }
    .sig-table td {
        width: 50%;
        border: 1px solid black;
        height: 80px;
        vertical-align: top;
        padding: 5px;
        font-size: 7pt;
    }

    /* --- PART II: COLUMNS & LINES --- */
    .part2-title {
        text-align: center;
        font-weight: bold;
        font-size: 9pt;
        margin-bottom: 15px;
        padding-bottom: 5px;
        border-bottom: 1px solid #ccc;
    }

    /* Column Container */
    .cols-container {
        column-count: 2;
        column-gap: 8mm;
        column-fill: auto;
        height: 980px; /* Forces content to flow to next page correctly if auto-flow is used */
        font-size: 7.8pt; /* Legal small print */
        text-align: justify;
        line-height: 1.18;
    }

    /* Flex row for line numbers */
    .r { display: flex; align-items: baseline; break-inside: avoid; }
    .n { 
        flex: 0 0 20px; 
        color: #444; 
        font-size: 6.5pt; 
        text-align: right; 
        padding-right: 4px; 
        user-select: none; 
    }
    .t { flex: 1; }

    /* Formatting Helper Classes */
    .h { font-weight: bold; display: block; margin-top: 8px; margin-bottom: 2px; } /* Section Header */
    .b { font-weight: bold; }
    .s { text-decoration: line-through; }
    
    /* --- PRINT SETTINGS --- */
    @media print {
        body { background: white; margin: 0; padding: 0; }
        .page { margin: 0; box-shadow: none; border: none; width: 100%; height: auto; page-break-after: always; }
        .action-bar { display: none; }
    }

    /* UI Button */
    .action-bar { width: 210mm; margin: 0 auto 15px; text-align: right; }
    .btn { padding: 8px 16px; background: #2c3e50; color: white; border: none; border-radius: 4px; cursor: pointer; font-family: sans-serif; }
    .btn-back { padding: 8px 16px; background: red; color: white; border: none; border-radius: 4px; cursor: pointer; font-family: sans-serif; }
    .btn:hover { background: #34495e; }

</style>
</head>
<body>

<div class="action-bar">
    <button class="btn-back" ng-click="cancel()">Back</button>
    <button class="btn" onclick="window.print()">Print Contract (PDF)</button>
</div>

<!-- ================= PAGE 1: PART I (BOXES) ================= -->
<div class="page">
    <h1>BOXTIME 2004</h1>
    <h2>Standard Time Charter Party for Container Vessels</h2>
    <div class="part-header">PART 1</div>

     <table class="boxtime-form">
        <!-- 4 Columns (25% each) -->
        <colgroup>
            <col style="width: 25%;">
            <col style="width: 25%;">
            <col style="width: 25%;">
            <col style="width: 25%;">
        </colgroup>
        
        <!-- Row 1 -->
        <tr>
            <td colspan="2"><span class="label">1. Shipbroker</span><span class="content">{{data.shipbroker}}</span></td>
            <td colspan="2"><span class="label">2. Place and Date</span><span class="content">{{data.placeDate}}</span></td>
        </tr>
        <!-- Row 2 -->
        <tr>
            <td colspan="2"><span class="label">3. Owners/Disponent Owners...</span><span class="content">{{data.owners}}</span></td>
            <td colspan="2"><span class="label">4. Charterers...</span><span class="content">{{data.charterers}}</span></td>
        </tr>
        <!-- Row 3 -->
        <tr>
            <td colspan="2"><span class="label">5. Vessel's Name</span><span class="content">{{data.vesselName}}</span></td>
            <td colspan="2"><span class="label">6. Call Sign</span><span class="content">{{data.callSign}}</span></td>
        </tr>
        <!-- Row 4 -->
        <tr>
            <td><span class="label">7. GRT/NRT</span><span class="content">{{data.grtNrt}}</span><div class="fine-print">See T/C Desc. – Cl 23</div></td>
            <td><span class="label">8. DWT on Summer Freeboard</span><span class="content">{{data.dwt}}</span><div class="fine-print">See T/C Desc. – Cl 23</div></td>
            <td colspan="2"><span class="label">9. TEU Capacity (Maximum)</span><span class="content">{{data.teu}}</span><div class="fine-print">See T/C Desc. – Cl 23</div></td>
        </tr>
        <!-- Row 5: Class | Speed | Consump -->
        <tr>
            <td colspan="2"><span class="label">10. Class (Cl.5)</span><span class="content">{{data.class}}</span></td>
            <td><span class="label">12. Service Speed</span><span class="content">{{data.speed}}</span><div class="fine-print">See T/C Desc. – Cl 23</div></td>
            <td><span class="label">13. Fuel Consump.</span><span class="content">{{data.consumption}}</span><div class="fine-print">See T/C Desc. – Cl 23</div></td>
        </tr>
        <!-- Row 6: Fuel Type (Left, spans 2 rows) | Flag (Right Top) -->
        <tr>
            <td colspan="2" rowspan="2">
                <span class="label">14. Type(s) of Fuel(s) (Cl. 12(d))</span>
                <span class="content">{{data.fuelType}}</span>
                <div class="fine-print center-text" style="margin-top: 15px;">See T/C Description – Clause 23</div>
            </td>
            <td colspan="2">
                <span class="label">11. Flag</span>
                <span class="content">{{data.flag}}</span>
            </td>
        </tr>
        <!-- Row 6b: Bunker Cap (Right Bottom) -->
        <tr>
            <td colspan="2">
                <span class="label">15. Maximum Bunker Capacity</span>
                <span class="content">{{data.bunkerCapacity}}</span>
                <div class="fine-print center-text">See T/C Description – Clause 29</div>
            </td>
        </tr>
        <!-- Row 7 -->
        <tr>
            <td colspan="2"><span class="label">16. Bunker/Price on Delivery</span><span class="content">{{data.bunkerDelivery}}</span><div class="fine-print center-text">See Clause 33, 34</div></td>
            <td colspan="2"><span class="label">17. Bunker/Price on Redelivery</span><span class="content">{{data.bunkerRedelivery}}</span><div class="fine-print center-text">See Clause 33, 34</div></td>
        </tr>
        <!-- Row 8 -->
        <tr>
            <td colspan="2"><span class="label">18. Place of Delivery</span><span class="content">{{data.placeDelivery}}</span></td>
            <td colspan="2"><span class="label">19. Earliest Date of Delivery</span><span class="content">{{data.earliestDate}}</span></td>
        </tr>
        <!-- Row 9 -->
        <tr>
            <td colspan="2"><span class="label">20. Latest Date of Delivery</span><span class="content">{{data.latestDate}}</span></td>
            <td colspan="2"><span class="label">21. Place of Redelivery</span><span class="content">{{data.placeRedelivery}}</span></td>
        </tr>
        <!-- Row 10 -->
        <tr>
            <td colspan="4"><span class="label">22. Trading Limits</span><span class="content">{{data.tradingLimits}}</span></td>
        </tr>
        <!-- Row 11 -->
        <tr>
            <td colspan="2"><span class="label">23. Period of Charter</span><span class="content">{{data.period}}</span></td>
            <td colspan="2"><span class="label">24. State number of Days Options...</span><span class="content">{{data.optionDays}}</span></td>
        </tr>
        <!-- Row 12 -->
        <tr>
            <td colspan="2"><span class="label">25. Rate of Hire per Day...</span><span class="content">{{data.hireRate}}</span></td>
            <td colspan="2"><span class="label">26. Quantity of Hazardous Goods...</span><span class="content" style="font-weight:normal;">{{data.hazQty}}</span></td>
        </tr>
        <!-- Row 13: Insured Value (Left, spans 2 rows) | Supercargo (Right Top) -->
        <tr>
            <td colspan="2" rowspan="2">
                <span class="label">27. Insured Value of Vessel (Cl.18(a))</span>
                <div style="margin-top:15px; font-weight: bold; text-align: center;">H&M Value US $ {{data.hmValue}}</div>
            </td>
            <td colspan="2"><span class="label">28. Daily Rate for Supercargo</span><span class="content">{{data.supercargoRate}}</span></td>
        </tr>
        <!-- Row 13b: Victualling (Right Bottom) -->
        <tr>
            <td colspan="2"><span class="label">29. Victualling Rate per Meal</span><span class="content">{{data.victualRate}}</span></td>
        </tr>
        <!-- Row 14 -->
        <tr>
            <td colspan="2"><span class="label">30. Name of Owners' P & I Club</span><div class="content center-text">{{data.ownersClub}}</div></td>
            <td colspan="2"><span class="label">31. Name of Charterers' P & I Club</span><span class="content">{{data.chartererClub}}</span></td>
        </tr>
        <!-- Row 15 -->
        <tr>
            <td colspan="2"><span class="label">32. Charterers' max Claim...</span><div class="content center-text">{{data.claimLimit}}</div></td>
            <td colspan="2"><span class="label">33. General Average to be adjusted at</span><div class="content center-text">{{data.gaPlace}}</div></td>
        </tr>
        <!-- Row 16 -->
        <tr>
            <td colspan="2"><span class="label">34. Law and Arbitration (Cl.20)</span><div class="content">{{data.lawArbitration}}</div></td>
            <td colspan="2"><span class="label">35. Brokerage Commission...</span><div class="content center-text">{{data.brokerage}}</div></td>
        </tr>
        <!-- Row 17 -->
        <tr>
            <td colspan="4" style="height: 40px;"><span class="label">36. Number of Additional Clauses...</span><span class="content">{{data.additionalClauses}}</span></td>
        </tr>
    </table>

    <div class="agreement">
        It is mutually agreed between the party mentioned in Box 3 (hereinafter referred to as “the Owners”) and the Party mentioned in Box 4 (hereinafter referred to as “the Charterers”) that this Contract shall be performed in accordance with the conditions contained in PART I including additional clauses, if any agreed and stated in Box 34, and PART II as well as PART III. In the event of a conflict of conditions, the provisions of PART I and PART III shall prevail over those of PART II to the extent of such conflict but no further.
    </div>

    <table class="sig-table">
        <tr>
            <td><span class="label">Signature(Owners)</span></td>
            <td><span class="label">Signature(Charterers)</span></td>
        </tr>
    </table>
</div>

<!-- ================= PAGE 2: PART II ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">1</div><div class="t">It is agreed on the date shown in Box 2 between the party</div></div>
        <div class="r"><div class="n">2</div><div class="t">named in Box 3 as the Owners of the Vessel named in Box 5</div></div>
        <div class="r"><div class="n">3</div><div class="t">and the party named in Box 4 as the Charterers as follows:</div></div>
        <div class="r"><div class="n">4</div><div class="t h">1. Period of Charter Party and Delivery</div></div>
        <div class="r"><div class="n">5</div><div class="t"><span class="b">(a) Period:</span> In consideration of the hire detailed in Box</div></div>
        <div class="r"><div class="n">6</div><div class="t">25 the Owners let and the Charterers hire the Vessel</div></div>
        <div class="r"><div class="n">7</div><div class="t">for the period together with any optional extension(s)</div></div>
        <div class="r"><div class="n">8</div><div class="t">thereto as indicated in Box 23. Such options, always at</div></div>
        <div class="r"><div class="n">9</div><div class="t">the Charterers’ discretion, must be declared to the</div></div>
        <div class="r"><div class="n">10</div><div class="t">Owners within the period as indicated in Box 24.</div></div>
        <div class="r"><div class="n">11</div><div class="t"><span class="b">(b) Delivery Place:</span> The Owners shall deliver the</div></div>
        <div class="r"><div class="n">12</div><div class="t">Vessel to the Charterers at the Place of Delivery as</div></div>
        <div class="r"><div class="n">13</div><div class="t">indicated in Box 18. <span class="s">If the Owners are unable to deliver</span></div></div>
        <div class="r"><div class="n">14</div><div class="t"><span class="s">the Vessel at the Place of Delivery as indicated in Box</span></div></div>
        <div class="r"><div class="n">15</div><div class="t"><span class="s">11 for any reason beyond the control of the Owners,</span></div></div>
        <div class="r"><div class="n">16</div><div class="t"><span class="s">delivery shall take place at the nearest point to the</span></div></div>
        <div class="r"><div class="n">17</div><div class="t"><span class="s">nominated Place of Delivery to which the Vessel may</span></div></div>
        <div class="r"><div class="n">18</div><div class="t"><span class="s">safely and reasonably proceed. The Owners shall give</span></div></div>
        <div class="r"><div class="n">19</div><div class="t"><span class="s">written notice of readiness to deliver to the Charterers</span></div></div>
        <div class="r"><div class="n">20</div><div class="t"><span class="s">and/or the Charterers’ local agents when in position</span></div></div>
        <div class="r"><div class="n">21</div><div class="t"><span class="s">to come on hire.</span></div></div>
        <div class="r"><div class="n">22</div><div class="t"><span class="b">(c) Delivery Time:</span> Unless otherwise agreed by the</div></div>
        <div class="r"><div class="n">23</div><div class="t">Charterers, delivery shall take place no earlier than the</div></div>
        <div class="r"><div class="n">24</div><div class="t">time/date stated in Box 19 and no later than the time/</div></div>
        <div class="r"><div class="n">25</div><div class="t">date stated in Box 20. Delivery shall be effected at any</div></div>
        <div class="r"><div class="n">26</div><div class="t">time, day or night, Saturdays, Sundays and holidays</div></div>
        <div class="r"><div class="n">27</div><div class="t">included. Should the Vessel not be delivered by the</div></div>
        <div class="r"><div class="n">28</div><div class="t">date/time stated in Box 19 the Charterers shall have</div></div>
        <div class="r"><div class="n">29</div><div class="t">the option to cancel this Charter Party without prejudice</div></div>
        <div class="r"><div class="n">30</div><div class="t">to any claims the Charterers may otherwise have on</div></div>
        <div class="r"><div class="n">31</div><div class="t">the Owners under this Charter Party. If the Owners</div></div>
        <div class="r"><div class="n">32</div><div class="t">anticipate that the Vessel will not be ready for delivery</div></div>
        <div class="r"><div class="n">33</div><div class="t">by the date/time stated in Box 19, they may notify the</div></div>
        <div class="r"><div class="n">34</div><div class="t">Charterers in writing, stating the anticipated new date</div></div>
        <div class="r"><div class="n">35</div><div class="t">of readiness for delivery, proposing a new cancelling</div></div>
        <div class="r"><div class="n">36</div><div class="t">date/time and requiring the Charterers to declare</div></div>
        <div class="r"><div class="n">37</div><div class="t">whether they will cancel or will take delivery of the</div></div>
        <div class="r"><div class="n">38</div><div class="t">Vessel. Should the Charterers elect not to cancel or</div></div>
        <div class="r"><div class="n">39</div><div class="t">should they fail to reply within two (2) working days (as</div></div>
        <div class="r"><div class="n">40</div><div class="t">applying at the Charterers’ place of business as</div></div>
        <div class="r"><div class="n">41</div><div class="t">indicated in Box 4) of receipt of such notification, then</div></div>
        <div class="r"><div class="n">42</div><div class="t">unless otherwise agreed, the proposed new cancelling</div></div>
        <div class="r"><div class="n">43</div><div class="t">date/time will replace the date/time stated in Box 18.</div></div>
        <div class="r"><div class="n">44</div><div class="t"><span class="b">(d) Vessel’s Condition:</span> At the time of delivery the</div></div>
        <div class="r"><div class="n">45</div><div class="t">Vessel shall be clean and in all respects fit to receive</div></div>
        <div class="r"><div class="n">46</div><div class="t">ISO standard containers, failing which</div></div>
        <div class="r"><div class="n">47</div><div class="t">the Vessel shall be off hire from the time of rejection</div></div>
        <div class="r"><div class="n">48</div><div class="t">until she is deemed ready.</div></div>
        <div class="r"><div class="n">49</div><div class="t"><span class="b">(e) Charterers’ Acceptance:</span> Acceptance of delivery of</div></div>
        <div class="r"><div class="n">50</div><div class="t">the Vessel shall not prejudice the Charterers’ rights</div></div>
        <div class="r"><div class="n">51</div><div class="t">against the Owners under this Charter Party.</div></div>
        <div class="r"><div class="n">52</div><div class="t h">2. Owners’ Undertaking</div></div>
        <div class="r"><div class="n">53</div><div class="t">The Owners undertake that, on delivery, the Vessel</div></div>
        <div class="r"><div class="n">54</div><div class="t">shall be of the description set out in PARTS I and III</div></div>
        <div class="r"><div class="n">55</div><div class="t">(Vessel’s Description) hereof.</div></div>
        <div class="r"><div class="n">56</div><div class="t h">3. Trading Limits</div></div>
        <div class="r"><div class="n">57</div><div class="t"><span class="b">(a) Trading Limits:</span> The Vessel shall be employed in</div></div>
        <div class="r"><div class="n">58</div><div class="t">lawful trades within International Navigating Limits (INL)</div></div>
        <div class="r"><div class="n">59</div><div class="t">and within the Trading Limits as indicated in Box 22</div></div>
        <div class="r"><div class="n">60</div><div class="t">for the carriage of lawful goods between safe ports or</div></div>
        <div class="r"><div class="n">61</div><div class="t">places where she can safely lie always afloat.</div></div>
        <div class="r"><div class="n">62</div><div class="t"><span class="b">(b) Excepted Countries:</span> The Owners warrant that, at</div></div>
        <div class="r"><div class="n">63</div><div class="t">the time of delivery, the Vessel has not traded to any</div></div>
        <div class="r"><div class="n">64</div><div class="t">countries which would make the Vessel unacceptable</div></div>
        <div class="r"><div class="n">65</div><div class="t">for calls at ports within the Trading Limits as indicated</div></div>
        <div class="r"><div class="n">66</div><div class="t">in Box 22 provided that the Charterers have supplied a</div></div>
        <div class="r"><div class="n">67</div><div class="t">list of such countries during negotiations.</div></div>
        <div class="r"><div class="n">68</div><div class="t h">4. Cargo Restrictions and Exclusions</div></div>
        <div class="r"><div class="n">69</div><div class="t">Except as provided below, the Vessel shall be used</div></div>
        <div class="r"><div class="n">70</div><div class="t">exclusively for the carriage of goods in containers</div></div>
        <div class="r"><div class="n">71</div><div class="t">complying with the International Convention for Safe</div></div>
        <div class="r"><div class="n">72</div><div class="t">Containers and in accordance with the Vessel’s</div></div>
        <div class="r"><div class="n">73</div><div class="t">configuration.</div></div>
        <div class="r"><div class="n">74</div><div class="t"><span class="b">(a) Uncontainerised Goods:</span> Uncontainerised goods</div></div>
        <div class="r"><div class="n">75</div><div class="t">may be carried only with the prior written consent of the</div></div>
        <div class="r"><div class="n">76</div><div class="t">Owners and the Master.</div></div>
        <div class="r"><div class="n">77</div><div class="t"><span class="b">(b) Excluded Cargoes:</span> Without prejudice to the</div></div>
        <div class="r"><div class="n">78</div><div class="t">generality of the foregoing, the following cargoes shall</div></div>
        <div class="r"><div class="n">79</div><div class="t">be excluded: livestock, arms, ammunition, explosives,</div></div>
        <div class="r"><div class="n">80</div><div class="t">chemical and toxic waste, nuclear and radioactive</div></div>
        <div class="r"><div class="n">81</div><div class="t">material other than radioactive isotopes as described</div></div>
        <div class="r"><div class="n">82</div><div class="t">in sub-clause (d) of this clause and any other</div></div>
        <div class="r"><div class="n">83</div><div class="t">cargoes enumerated in Box 17.</div></div>
        <div class="r"><div class="n">84</div><div class="t"><span class="b">(c) Hazardous Goods:</span> The Owners agree that</div></div>
        <div class="r"><div class="n">85</div><div class="t">the Charterers may carry the maximum quantity as</div></div>
        <div class="r"><div class="n">86</div><div class="t">indicated in Box 26 of hazardous goods in containers,</div></div>
        <div class="r"><div class="n">87</div><div class="t">provided same are loaded, stowed, discharged and</div></div>
        <div class="r"><div class="n">88</div><div class="t">documented in accordance with the Vessel’s document</div></div>
        <div class="r"><div class="n">89</div><div class="t">of compliance, IMO regulations, any mandatory</div></div>
        <div class="r"><div class="n">90</div><div class="t">local requirements and regulations of the flag state.</div></div>
        <div class="r"><div class="n">91</div><div class="t"><span class="s">(d) Radioactive Goods: Radioactive goods other than</span></div></div>
        <div class="r"><div class="n">92</div><div class="t"><span class="s">isotopes shall be excluded. Radioactive isotopes may</span></div></div>
        <div class="r"><div class="n">93</div><div class="t"><span class="s">be carried only with the prior written consent of the</span></div></div>
        <div class="r"><div class="n">94</div><div class="t"><span class="s">Owners and the Master and provided that they are of</span></div></div>
        <div class="r"><div class="n">95</div><div class="t"><span class="s">such a category as not to invalidate the Vessel’s P&I</span></div></div>
        <div class="r"><div class="n">96</div><div class="t"><span class="s">and/or Hull and Machinery cover.</span></div></div>
        <div class="r"><div class="n">97</div><div class="t h">5. Redelivery</div></div>
        <div class="r"><div class="n">98</div><div class="t"><span class="b">(a) Place of Redelivery:</span> Unless otherwise agreed</div></div>
        <div class="r"><div class="n">99</div><div class="t">by the Owners or provided elsewhere to the contrary, the</div></div>
        <div class="r"><div class="n">100</div><div class="t">Charterers shall redeliver the Vessel at the Place of</div></div>
        <div class="r"><div class="n">101</div><div class="t">Redelivery as stated in Box 14 in the same condition to</div></div>
        <div class="r"><div class="n">102</div><div class="t">that pertaining when the Vessel was delivered, fair wear</div></div>
        <div class="r"><div class="n">103</div><div class="t">and tear excepted, at the end of the period as indicated</div></div>
        <div class="r"><div class="n">104</div><div class="t">in Box 19.</div></div>
        <div class="r"><div class="n">105</div><div class="t"><span class="b">(b) Notice:</span> Unless otherwise stated in Box 15, the</div></div>
        <div class="r"><div class="n">106</div><div class="t">Charterers shall give the Owners minimum forty-five (45)</div></div>
        <div class="r"><div class="n">107</div><div class="t">days notice of expected date of redelivery and redelivery</div></div>
        <div class="r"><div class="n">108</div><div class="t">range, if applicable. Such notice shall be updated thirty</div></div>
        <div class="r"><div class="n">109</div><div class="t">(30) days prior to expected date of redelivery at which</div></div>
        <div class="r"><div class="n">110</div><div class="t">time the Charterers shall also nominate the definite</div></div>
        <div class="r"><div class="n">111</div><div class="t">Place of Redelivery. Notice of expected date of redelivery shall</div></div>
        <div class="r"><div class="n">112</div><div class="t">subsequently be updated ten (10), five (5) and two (2)</div></div>
        <div class="r"><div class="n">113</div><div class="t">days prior to redelivery.</div></div>
        <div class="r"><div class="n">114</div><div class="t"><span class="b">(c) Cleanliness:</span> At the time of redelivery the Vessel</div></div>
        <div class="r"><div class="n">115</div><div class="t">shall be clean and fit to load containers and goods.</div></div>
        <div class="r"><div class="n">116</div><div class="t"><span class="b">(d) Final Voyage:</span> The Charterers shall arrange the</div></div>
        <div class="r"><div class="n">117</div><div class="t">Vessel’s trading so as to permit redelivery at the place</div></div>
        <div class="r"><div class="n">118</div><div class="t">and in the period as indicated in Boxes 14 and 19,</div></div>
        <div class="r"><div class="n">119</div><div class="t">respectively. If the Vessel is not chartered for a</div></div>
        <div class="r"><div class="n">120</div><div class="t">minimum/maximum period and the Vessel is sent on a</div></div>
        <div class="r"><div class="n">121</div><div class="t">final voyage reasonably calculated to allow redelivery</div></div>
        <div class="r"><div class="n">122</div><div class="t">within such period at the Place of Redelivery, and the</div></div>
        <div class="r"><div class="n">123</div><div class="t">voyage is prolonged for reasons beyond the Charterers’</div></div>
        <div class="r"><div class="n">124</div><div class="t">control, the Charterers shall have the use of the Vessel</div></div>
    </div>
</div>

<!-- ================= PAGE 3 (Lines 125-242) ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">125</div><div class="t">at the rate and on the conditions of this Charter Party</div></div>
        <div class="r"><div class="n">126</div><div class="t">for such extended time as may be required for</div></div>
        <div class="r"><div class="n">127</div><div class="t">completion of said voyage and redelivery as aforesaid.</div></div>
        <div class="r"><div class="n">128</div><div class="t h">6. Owners’ Obligations</div></div>
        <div class="r"><div class="n">129</div><div class="t">The Owners shall deliver the Vessel in the Class</div></div>
        <div class="r"><div class="n">130</div><div class="t">indicated in Box 18 and in a thoroughly efficient state of</div></div>
        <div class="r"><div class="n">131</div><div class="t">hull and machinery and shall exercise due diligence to</div></div>
        <div class="r"><div class="n">132</div><div class="t">maintain the Vessel in such Class and in every way fit</div></div>
        <div class="r"><div class="n">133</div><div class="t">for the service throughout the period of this Charter</div></div>
        <div class="r"><div class="n">134</div><div class="t">Party.</div></div>
        <div class="r"><div class="n">135</div><div class="t">The Owners shall provide and pay the costs of the</div></div>
        <div class="r"><div class="n">136</div><div class="t">following:</div></div>
        <div class="r"><div class="n">137</div><div class="t"><span class="b">(a) Lashings:</span></div></div>
        <div class="r"><div class="n">138</div><div class="t">(i) The Owners shall supply and throughout the</div></div>
        <div class="r"><div class="n">139</div><div class="t">currency of this Charter Party arrange for sufficient</div></div>
        <div class="r"><div class="n">140</div><div class="t">lashings and securing equipment to facilitate the</div></div>
        <div class="r"><div class="n">141</div><div class="t">proper lashing and securing of the maximum</div></div>
        <div class="r"><div class="n">142</div><div class="t">number of containers which may be carried in</div></div>
        <div class="r"><div class="n">143</div><div class="t">accordance with the details provided in Box 10 and</div></div>
        <div class="r"><div class="n">144</div><div class="t">(Vessel’s Description) hereto. The</div></div>
        <div class="r"><div class="n">145</div><div class="t">Owners warrant that both the strength of the</div></div>
        <div class="r"><div class="n">146</div><div class="t">lashings and the design of the lashing patterns</div></div>
        <div class="r"><div class="n">147</div><div class="t">are adequate for stowage in accordance with the</div></div>
        <div class="r"><div class="n">148</div><div class="t">Cargo Securing Manual and that these have been</div></div>
        <div class="r"><div class="n">149</div><div class="t">approved by the Vessel’s Classification Society.</div></div>
        <div class="r"><div class="n">150</div><div class="t">(ii) The Master shall supervise the stevedores</div></div>
        <div class="r"><div class="n">151</div><div class="t">undertaking the tasks outlined in Clause 7(b) and</div></div>
        <div class="r"><div class="n">152</div><div class="t">ensure that all lashings are regularly checked</div></div>
        <div class="r"><div class="n">153</div><div class="t">whilst at sea, weather permitting.</div></div>
        <div class="r"><div class="n">154</div><div class="t"><span class="b">(b) Crew Assistance</span> which shall include:</div></div>
        <div class="r"><div class="n">155</div><div class="t">(i) preparing the Vessel’s cranes, derricks, winches</div></div>
        <div class="r"><div class="n">156</div><div class="t">and/or cargo handling gear for use,</div></div>
        <div class="r"><div class="n">157</div><div class="t">(ii) opening and closing any hatches (other than</div></div>
        <div class="r"><div class="n">158</div><div class="t">pontoon type hatches), ramps and other means</div></div>
        <div class="r"><div class="n">159</div><div class="t">of access to containers and goods,</div></div>
        <div class="r"><div class="n">160</div><div class="t">(iii) docking, undocking and shifting operations in port,</div></div>
        <div class="r"><div class="n">161</div><div class="t">(iv) bunkering,</div></div>
        <div class="r"><div class="n">162</div><div class="t">(v) maintaining power during loading and discharging</div></div>
        <div class="r"><div class="n">163</div><div class="t">operations,</div></div>
        <div class="r"><div class="n">164</div><div class="t">(vi) instructing crane drivers and winchmen in use of</div></div>
        <div class="r"><div class="n">165</div><div class="t">Vessel’s gear,</div></div>
        <div class="r"><div class="n">166</div><div class="t">(vii) plugging/unplugging, monitoring and recording</div></div>
        <div class="r"><div class="n">167</div><div class="t">performances of the Charterers’ refrigerated</div></div>
        <div class="r"><div class="n">168</div><div class="t">containers and power packs, weather permitting.</div></div>
        <div class="r"><div class="n">169</div><div class="t">(See Clause 20)</div></div>
        <div class="r"><div class="n">170</div><div class="t">The above services shall be rendered by the crew if</div></div>
        <div class="r"><div class="n">171</div><div class="t">required, provided port and local labour regulations</div></div>
        <div class="r"><div class="n">172</div><div class="t">permit, and any overtime incurred shall be for the</div></div>
        <div class="r"><div class="n">173</div><div class="t">account of the Owners.</div></div>
        <div class="r"><div class="n">174</div><div class="t"><span class="b">(c) Documentation:</span> Any documentation relating to the</div></div>
        <div class="r"><div class="n">175</div><div class="t">Vessel as required at the commencement of this Charter</div></div>
        <div class="r"><div class="n">176</div><div class="t">Party to permit the Vessel to trade within the Trading</div></div>
        <div class="r"><div class="n">177</div><div class="t">Limits provided in Box 22, including but not limited to</div></div>
        <div class="r"><div class="n">178</div><div class="t">international tonnage certificate, Suez and Panama</div></div>
        <div class="r"><div class="n">179</div><div class="t">tonnage certificates, certificate of registry, certificates</div></div>
        <div class="r"><div class="n">180</div><div class="t">relating to the Vessel’s gear and equipment and</div></div>
        <div class="r"><div class="n">181</div><div class="t">certificates of financial responsibility for oil pollution as</div></div>
        <div class="r"><div class="n">182</div><div class="t">long as such oil pollution certificates can be obtained</div></div>
        <div class="r"><div class="n">183</div><div class="t">by the Owners in the market on ordinary commercial</div></div>
        <div class="r"><div class="n">184</div><div class="t">terms. Such documentation shall be maintained during</div></div>
        <div class="r"><div class="n">185</div><div class="t">the currency of this Charter Party as necessary. (See</div></div>
        <div class="r"><div class="n">186</div><div class="t">Clause 11 (a))</div></div>
        <div class="r"><div class="n">187</div><div class="t"><span class="b">(d) Insurance of the Vessel:</span> (See Clause 23)</div></div>
        <div class="r"><div class="n">188</div><div class="t"><span class="b">(e) Deratisation:</span> The provision of certificates of</div></div>
        <div class="r"><div class="n">189</div><div class="t">deratisation at the commencement of this Charter Party</div></div>
        <div class="r"><div class="n">190</div><div class="t">and the renewal thereof throughout the currency of this</div></div>
        <div class="r"><div class="n">191</div><div class="t">Charter Party, except if this is required as a result of</div></div>
        <div class="r"><div class="n">192</div><div class="t">the Charterers’ containers and goods carried and/or</div></div>
        <div class="r"><div class="n">193</div><div class="t">ports visited under this Charter Party, in which case all</div></div>
        <div class="r"><div class="n">194</div><div class="t">expenses caused thereby shall be for the account of</div></div>
        <div class="r"><div class="n">195</div><div class="t">the Charterers.</div></div>
        <div class="r"><div class="n">196</div><div class="t"><span class="b">(f) Smuggling:</span> In the event of smuggling by the</div></div>
        <div class="r"><div class="n">197</div><div class="t">Master, Officers and/or crew, the Owners shall bear the</div></div>
        <div class="r"><div class="n">198</div><div class="t">cost of any fines, taxes or imposts levied and the Vessel</div></div>
        <div class="r"><div class="n">199</div><div class="t">shall be off hire for any time lost as a result thereof (see</div></div>
        <div class="r"><div class="n">200</div><div class="t">Clauses 7(k) and 16(f)) and any security required shall</div></div>
        <div class="r"><div class="n">201</div><div class="t">be provided by the Owners.</div></div>
        <div class="r"><div class="n">202</div><div class="t h">7. Charterers’ Obligations</div></div>
        <div class="r"><div class="n">203</div><div class="t">The Charterers shall provide and/or pay the costs of</div></div>
        <div class="r"><div class="n">204</div><div class="t">and/or ensure the following throughout the currency</div></div>
        <div class="r"><div class="n">205</div><div class="t">of this Charter Party:</div></div>
        <div class="r"><div class="n">206</div><div class="t"><span class="b">(a) Provision of Details of Containers and Goods:</span> The</div></div>
        <div class="r"><div class="n">207</div><div class="t">provision of full and accurate details of containers and</div></div>
        <div class="r"><div class="n">208</div><div class="t">goods (including any documentation required at any</div></div>
        <div class="r"><div class="n">209</div><div class="t">ports of call), their weights and stowage positions</div></div>
        <div class="r"><div class="n">210</div><div class="t">to the Master as early as possible but not later than</div></div>
        <div class="r"><div class="n">211</div><div class="t">upon arrival at the port of loading, with regular</div></div>
        <div class="r"><div class="n">212</div><div class="t">updating thereof and the provision of a full and accurate plan of</div></div>
        <div class="r"><div class="n">213</div><div class="t">the stowage of all containers and goods actually loaded</div></div>
        <div class="r"><div class="n">214</div><div class="t">prior to sailing. Such details shall include:</div></div>
        <div class="r"><div class="n">215</div><div class="t">(i) gross weights of containers,</div></div>
        <div class="r"><div class="n">216</div><div class="t">(ii) any feature of the goods requiring attention by</div></div>
        <div class="r"><div class="n">217</div><div class="t">the crew during the voyage, including, but not</div></div>
        <div class="r"><div class="n">218</div><div class="t">limited to, any hazardous or other dangerous</div></div>
        <div class="r"><div class="n">219</div><div class="t">feature and/or the need for carriage within a</div></div>
        <div class="r"><div class="n">220</div><div class="t">specified temperature range.</div></div>
        <div class="r"><div class="n">221</div><div class="t"><span class="b">(b) Stevedoring:</span> All stevedoring operations during the</div></div>
        <div class="r"><div class="n">222</div><div class="t">currency of this Charter Party including, but not limited to,</div></div>
        <div class="r"><div class="n">223</div><div class="t">receipt, loading, handling, stowing, lashing, securing,</div></div>
        <div class="r"><div class="n">224</div><div class="t">unsecuring, unlashing, unstowing, discharging, tallying</div></div>
        <div class="r"><div class="n">225</div><div class="t">and delivering of all containers and uncontainerised goods.</div></div>
        <div class="r"><div class="n">226</div><div class="t"><span class="b">(c) Lashings:</span> Should any additional or alternative</div></div>
        <div class="r"><div class="n">227</div><div class="t">lashings to those supplied by the Owners be required,</div></div>
        <div class="r"><div class="n">228</div><div class="t">these shall be supplied by the Charterers at their</div></div>
        <div class="r"><div class="n">229</div><div class="t">expense and such additional or alternative lashings to</div></div>
        <div class="r"><div class="n">230</div><div class="t">to be classification society approved and in good</div></div>
        <div class="r"><div class="n">231</div><div class="t">working order. Should the Charterers supply gear or</div></div>
        <div class="r"><div class="n"></div><div class="t">equipment,</div></div>
        <div class="r"><div class="n">232</div><div class="t">the Master shall keep a record and care for them. Such</div></div>
        <div class="r"><div class="n">233</div><div class="t">gear or equipment shall be redelivered to the Charterers</div></div>
        <div class="r"><div class="n">234</div><div class="t">in the same condition as when supplied fair wear and</div></div>
        <div class="r"><div class="n">235</div><div class="t">tear excepted.</div></div>
        <div class="r"><div class="n">236</div><div class="t"><span class="b">(d) Condition of Containers:</span> All containers carried</div></div>
        <div class="r"><div class="n">237</div><div class="t">pursuant to this Charter Party shall be constructed to a</div></div>
        <div class="r"><div class="n">238</div><div class="t">design approved by a classification society and properly</div></div>
        <div class="r"><div class="n">239</div><div class="t">maintained. Reefer containers shall have passed a “pre-</div></div>
        <div class="r"><div class="n">240</div><div class="t">trip inspection” and shall be in good working order.</div></div>
        <div class="r"><div class="n">241</div><div class="t"><span class="b">(e) Stowage in Containers:</span> The proper and careful</div></div>
        <div class="r"><div class="n">242</div><div class="t">loading, stowage, lashing and securing of the goods in</div></div>
    </div>
</div>

<!-- ================= PAGE 4 (Lines 243-364) ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">243</div><div class="t">the containers (including securing to flat rack containers).</div></div>
        <div class="r"><div class="n">244</div><div class="t"><span class="b">(f) Stowage:</span> The Charterers shall ensure that</div></div>
        <div class="r"><div class="n">245</div><div class="t">stowage is effected in accordance with the requirements</div></div>
        <div class="r"><div class="n">246</div><div class="t">of this Charter Party and that stack and tier weights</div></div>
        <div class="r"><div class="n">247</div><div class="t">and lashing gear break loads are not exceeded.</div></div>
        <div class="r"><div class="n">248</div><div class="t"><span class="b">(g) Operating Expenses:</span> All port charges, light and</div></div>
        <div class="r"><div class="n">249</div><div class="t">canal dues, customary pilotage, towage, consular</div></div>
        <div class="r"><div class="n">250</div><div class="t">charges, and all other charges and expenses</div></div>
        <div class="r"><div class="n">251</div><div class="t">relating to the operation of the Vessel not otherwise provided</div></div>
        <div class="r"><div class="n">252</div><div class="t">for in this Charter Party, other than charges or expenses</div></div>
        <div class="r"><div class="n">253</div><div class="t">relating to the crew.</div></div>
        <div class="r"><div class="n">254</div><div class="t"><span class="b">(h) Bunker Fuel:</span> (See Clause 12)</div></div>
        <div class="r"><div class="n">255</div><div class="t"><span class="b">(i) Agency Costs:</span> All agency fees and expenses for</div></div>
        <div class="r"><div class="n">256</div><div class="t">normal ship’s husbandry at all ports or places of call.</div></div>
        <div class="r"><div class="n">257</div><div class="t"><span class="b">(j) Advances to Master:</span> At ports where it is practically</div></div>
        <div class="r"><div class="n">258</div><div class="t">possible the Charterers shall procure that their local</div></div>
        <div class="r"><div class="n">259</div><div class="t">agents shall, upon request by the Master, make funds</div></div>
        <div class="r"><div class="n">260</div><div class="t">available to him, which advances the Charterers may</div></div>
        <div class="r"><div class="n">261</div><div class="t">recoup from the Owners by deduction from the hire</div></div>
        <div class="r"><div class="n">262</div><div class="t">payments in accordance with Clause 8(d). Such</div></div>
        <div class="r"><div class="n">263</div><div class="t">payments shall be subject to a 2.5 per cent. commission</div></div>
        <div class="r"><div class="n">264</div><div class="t">payable to the Charterers.</div></div>
        <div class="r"><div class="n">265</div><div class="t"><span class="b">(k) Contraband:</span> In the event that contraband and/or</div></div>
        <div class="r"><div class="n">266</div><div class="t">unmanifested goods are found to have been shipped</div></div>
        <div class="r"><div class="n">267</div><div class="t">as part of the goods and/or in containers on board,</div></div>
        <div class="r"><div class="n">268</div><div class="t">any fines, penalties or taxes levied shall be for the</div></div>
        <div class="r"><div class="n">269</div><div class="t">Charterers’ account, and the Vessel shall remain on</div></div>
        <div class="r"><div class="n">270</div><div class="t">hire during any time lost as a result thereof. In this event</div></div>
        <div class="r"><div class="n">271</div><div class="t">any security required shall be provided by the</div></div>
        <div class="r"><div class="n">272</div><div class="t">Charterers.</div></div>
        <div class="r"><div class="n">273</div><div class="t h">8. Hire</div></div>
        <div class="r"><div class="n">274</div><div class="t"><span class="b">(a) Rate:</span> The Charterers shall pay hire per day or pro</div></div>
        <div class="r"><div class="n">275</div><div class="t">rata for any part of a day from the time the Vessel is</div></div>
        <div class="r"><div class="n">276</div><div class="t">delivered to the Charterers until her redelivery to the</div></div>
        <div class="r"><div class="n">277</div><div class="t">Owners, in the currency and at the rate stated in Box</div></div>
        <div class="r"><div class="n">278</div><div class="t">25. All calculation of hire shall be made by reference to</div></div>
        <div class="r"><div class="n">279</div><div class="t">UTC (Universal Time Coordinated).</div></div>
        <div class="r"><div class="n">280</div><div class="t"><span class="b">(b) Payment:</span> Subject to sub-clause (d) payment of</div></div>
        <div class="r"><div class="n">281</div><div class="t">hire shall be made in advance in full, without discount</div></div>
        <div class="r"><div class="n">282</div><div class="t">every 15 days to the Owners’ bank account designated</div></div>
        <div class="r"><div class="n">283</div><div class="t">or to such other account as the Owners may</div></div>
        <div class="r"><div class="n">284</div><div class="t">from time to time designate in writing, in funds available</div></div>
        <div class="r"><div class="n">285</div><div class="t">to the Owners on the due date.</div></div>
        <div class="r"><div class="n">286</div><div class="t"><span class="b">(c) Default:</span> Where there is a failure to pay hire by the</div></div>
        <div class="r"><div class="n">287</div><div class="t">due date, the Owners shall notify the Charterers in</div></div>
        <div class="r"><div class="n">288</div><div class="t">writing of such failure. Within two (2) banking days <span class="s">(as</span></div></div>
        <div class="r"><div class="n">289</div><div class="t"><span class="s">recognised at the place of payment stated in Box 25)</span></div></div>
        <div class="r"><div class="n">290</div><div class="t">of receipt of such notification the Charterers shall pay</div></div>
        <div class="r"><div class="n">291</div><div class="t">the amount due, failing which the Owners shall have</div></div>
        <div class="r"><div class="n">292</div><div class="t">the right to suspend the performance of any or all of</div></div>
        <div class="r"><div class="n">293</div><div class="t">their obligations under this Charter Party and/or to</div></div>
        <div class="r"><div class="n">294</div><div class="t">withdraw the Vessel. If the Owners elect to suspend</div></div>
        <div class="r"><div class="n">295</div><div class="t">performance of the Charter in respect of a particular</div></div>
        <div class="r"><div class="n">296</div><div class="t">late payment, they may still, notwithstanding that</div></div>
        <div class="r"><div class="n">297</div><div class="t">suspension of performance, withdraw the Vessel from</div></div>
        <div class="r"><div class="n">298</div><div class="t">the Charter in respect of that late payment provided</div></div>
        <div class="r"><div class="n">299</div><div class="t">they give a further twenty-four (24) hours’ notice in</div></div>
        <div class="r"><div class="n">300</div><div class="t">writing of their intention to withdraw. Under no</div></div>
        <div class="r"><div class="n">301</div><div class="t">circumstances shall the act of suspending performance</div></div>
        <div class="r"><div class="n">302</div><div class="t">be construed as a waiver by the Owners of the right to</div></div>
        <div class="r"><div class="n">303</div><div class="t">withdraw in respect of the continuing failure to pay hire</div></div>
        <div class="r"><div class="n">304</div><div class="t">or any subsequent late payment of hire under this</div></div>
        <div class="r"><div class="n">305</div><div class="t">Charter Party. Throughout any period of suspended</div></div>
        <div class="r"><div class="n">306</div><div class="t">performance under this Clause, the Vessel is to be and</div></div>
        <div class="r"><div class="n">307</div><div class="t">shall remain on hire. The Charterers undertake to</div></div>
        <div class="r"><div class="n">308</div><div class="t">indemnify the Owners in respect of any liabilities</div></div>
        <div class="r"><div class="n">309</div><div class="t">incurred by the Owners under the bill of lading, waybill</div></div>
        <div class="r"><div class="n">310</div><div class="t">or any other contract of carriage as a consequence of</div></div>
        <div class="r"><div class="n">311</div><div class="t">the Owners’ proper suspension of and/or withdrawal</div></div>
        <div class="r"><div class="n">312</div><div class="t">from any or all of their obligations under this Charter</div></div>
        <div class="r"><div class="n">313</div><div class="t">Party.</div></div>
        <div class="r"><div class="n">314</div><div class="t"><span class="b">(d) Deductions:</span> On production of supporting vouchers</div></div>
        <div class="r"><div class="n">315</div><div class="t">the Charterers shall be entitled to deduct from the next</div></div>
        <div class="r"><div class="n">316</div><div class="t">hire due any expenditure incurred on behalf of the</div></div>
        <div class="r"><div class="n">317</div><div class="t">Owners under this Charter Party. If such expenditure</div></div>
        <div class="r"><div class="n">318</div><div class="t">is incurred in a currency other than that in which hire is</div></div>
        <div class="r"><div class="n">319</div><div class="t">payable, conversion into such currency for the purpose</div></div>
        <div class="r"><div class="n">320</div><div class="t">of deduction shall be effected at the rate of exchange</div></div>
        <div class="r"><div class="n">321</div><div class="t">prevailing on the date the expenditure was incurred.</div></div>
        <div class="r"><div class="n">322</div><div class="t"><span class="b">(e) Redelivery Adjustment:</span> Should the Vessel be on</div></div>
        <div class="r"><div class="n">323</div><div class="t">her voyage towards the port or place of redelivery at</div></div>
        <div class="r"><div class="n">324</div><div class="t">the time payment of hire becomes due, said payment</div></div>
        <div class="r"><div class="n">325</div><div class="t">shall be made for the estimated time necessary to</div></div>
        <div class="r"><div class="n">326</div><div class="t">complete the voyage, less the estimated value of the</div></div>
        <div class="r"><div class="n">327</div><div class="t">fuels remaining on board at redelivery. When the Vessel</div></div>
        <div class="r"><div class="n">328</div><div class="t">is redelivered to the Owners any undisputed difference</div></div>
        <div class="r"><div class="n">329</div><div class="t">shall be refunded to or paid by the Charterers as</div></div>
        <div class="r"><div class="n">330</div><div class="t">appropriate, but not later than thirty (30) days after</div></div>
        <div class="r"><div class="n">331</div><div class="t">redelivery of the Vessel.</div></div>
        <div class="r"><div class="n">332</div><div class="t h">9. Off Hire</div></div>
        <div class="r"><div class="n">333</div><div class="t">After delivery in accordance with Clause 1 hereof, the</div></div>
        <div class="r"><div class="n">334</div><div class="t">Vessel shall remain on hire until redelivered in</div></div>
        <div class="r"><div class="n">335</div><div class="t">accordance with Clause 5, except for the following</div></div>
        <div class="r"><div class="n">336</div><div class="t">periods:</div></div>
        <div class="r"><div class="n">337</div><div class="t"><span class="b">(a) Unable to Comply with Instructions:</span> If the Vessel</div></div>
        <div class="r"><div class="n">338</div><div class="t">is unable to comply with the instructions of the</div></div>
        <div class="r"><div class="n">339</div><div class="t">Charterers on account of:</div></div>
        <div class="r"><div class="n">340</div><div class="t">(i) any damage, defect, breakdown, or deficiency of</div></div>
        <div class="r"><div class="n">341</div><div class="t">the Vessel’s hull, machinery, equipment or repairs</div></div>
        <div class="r"><div class="n">342</div><div class="t">or maintenance thereto, including drydocking,</div></div>
        <div class="r"><div class="n">343</div><div class="t">excepting those occasions when Clauses 11(b)</div></div>
        <div class="r"><div class="n">344</div><div class="t">and 16(h) apply,</div></div>
        <div class="r"><div class="n">345</div><div class="t">(ii) any deficiency of the Master, Officers and/or crew,</div></div>
        <div class="r"><div class="n">346</div><div class="t">including the failure, refusal or inability of the</div></div>
        <div class="r"><div class="n">347</div><div class="t">Master, Officers and/or crew to perform service</div></div>
        <div class="r"><div class="n">348</div><div class="t">immediately required, whether or not within the</div></div>
        <div class="r"><div class="n">349</div><div class="t">control of the Owners,</div></div>
        <div class="r"><div class="n">350</div><div class="t">(iii) arrest of the Vessel at the suit of a party where a</div></div>
        <div class="r"><div class="n">351</div><div class="t">claim is not caused by the Charterers, their</div></div>
        <div class="r"><div class="n">352</div><div class="t">servants, agents or sub-contractors (see Clause</div></div>
        <div class="r"><div class="n">354</div><div class="t">6(f)),</div></div>
        <div class="r"><div class="n">355</div><div class="t">(iv) any delay occasioned by any breach by the</div></div>
        <div class="r"><div class="n">356</div><div class="t">Owners of any obligation or warranty in this</div></div>
        <div class="r"><div class="n">357</div><div class="t">Charter Party,</div></div>
        <div class="r"><div class="n">358</div><div class="t">(v) the terms of employment of Master, Officers and/</div></div>
        <div class="r"><div class="n">359</div><div class="t">or crew,</div></div>
        <div class="r"><div class="n">360</div><div class="t">then payment of hire shall cease for the time thereby</div></div>
        <div class="r"><div class="n">361</div><div class="t">lost.</div></div>
        <div class="r"><div class="n">362</div><div class="t"><span class="b">(b) Deviation:</span> In the event of the Vessel deviating</div></div>
        <div class="r"><div class="n">363</div><div class="t">(which expression includes putting back, or putting into</div></div>
        <div class="r"><div class="n">364</div><div class="t">any port or place other than that to which the vessel is</div></div>
    </div>
</div>

<!-- ================= PAGE 5 (Lines 365-488) ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">365</div><div class="t">bound under the instructions of the Charterers) other</div></div>
        <div class="r"><div class="n">366</div><div class="t">than to save life or property, hire shall cease to be</div></div>
        <div class="r"><div class="n">367</div><div class="t">payable from the commencement of such deviation until</div></div>
        <div class="r"><div class="n">368</div><div class="t">the time when the Vessel is again ready to resume her</div></div>
        <div class="r"><div class="n">369</div><div class="t">service from a position not less favourable to the</div></div>
        <div class="r"><div class="n">370</div><div class="t">Charterers than that at which the deviation commenced,</div></div>
        <div class="r"><div class="n">371</div><div class="t">provided always that due allowance shall be given to</div></div>
        <div class="r"><div class="n">372</div><div class="t">the Owners for any distance made good towards the</div></div>
        <div class="r"><div class="n">373</div><div class="t">Vessel’s destination and any bunkers saved. However,</div></div>
        <div class="r"><div class="n">374</div><div class="t">should the Vessel alter course to avoid bad weather or</div></div>
        <div class="r"><div class="n">375</div><div class="t">be driven into port or anchorage by stress of weather,</div></div>
        <div class="r"><div class="n">376</div><div class="t">the Vessel shall remain on hire and all costs thereby</div></div>
        <div class="r"><div class="n">377</div><div class="t">incurred shall be for the Charterers’ account.</div></div>
        <div class="r"><div class="n">378</div><div class="t"><span class="b">(c) Requisitions:</span> <span class="s">Should the Vessel be requisitioned</span></div></div>
        <div class="r"><div class="n">379</div><div class="t"><span class="s">by any government or governmental authority during</span></div></div>
        <div class="r"><div class="n">380</div><div class="t"><span class="s">the period of this Charter Party, it shall be off hire during</span></div></div>
        <div class="r"><div class="n">381</div><div class="t"><span class="s">the period of such requisition and any hire or other</span></div></div>
        <div class="r"><div class="n">382</div><div class="t"><span class="s">compensation paid by any government or governmental</span></div></div>
        <div class="r"><div class="n">383</div><div class="t"><span class="s">authority in respect of such requisition shall be paid to</span></div></div>
        <div class="r"><div class="n">384</div><div class="t"><span class="s">the Owners. However, the Charterers shall have the</span></div></div>
        <div class="r"><div class="n">385</div><div class="t"><span class="s">option of cancelling the balance period of this Charter</span></div></div>
        <div class="r"><div class="n">386</div><div class="t"><span class="s">Party, provided this option is exercised within 14 days</span></div></div>
        <div class="r"><div class="n">387</div><div class="t"><span class="s">of receipt of notice of requisition.</span></div></div>
        <div class="r"><div class="n">388</div><div class="t"><span class="b">(d) Addition to Charter Period:</span> Any time during which</div></div>
        <div class="r"><div class="n">389</div><div class="t">the Vessel is off hire under this Charter Party may be</div></div>
        <div class="r"><div class="n">390</div><div class="t">added to the charter period, at the option of the</div></div>
        <div class="r"><div class="n">391</div><div class="t">Charterers. Such option shall be declared not less than</div></div>
        <div class="r"><div class="n">392</div><div class="t">two months before the earliest possible redelivery date</div></div>
        <div class="r"><div class="n">393</div><div class="t">of the period in which the off hire occurred or, if less</div></div>
        <div class="r"><div class="n">394</div><div class="t">than two months before the earliest possible redelivery</div></div>
        <div class="r"><div class="n">395</div><div class="t">date, latest two weeks after the off hire period ended. If</div></div>
        <div class="r"><div class="n">396</div><div class="t">the Charterers exercise their option to extend the charter</div></div>
        <div class="r"><div class="n">397</div><div class="t">period pursuant to this sub-clause, the charter period</div></div>
        <div class="r"><div class="n">398</div><div class="t">shall be deemed to include such extension and hire</div></div>
        <div class="r"><div class="n">399</div><div class="t">shall be payable at the rate(s) which would otherwise</div></div>
        <div class="r"><div class="n">400</div><div class="t">have been payable during each period of off hire.</div></div>
        <div class="r"><div class="n">401</div><div class="t h">10. Loss of Vessel</div></div>
        <div class="r"><div class="n">402</div><div class="t">Should the Vessel be lost, or become a constructive</div></div>
        <div class="r"><div class="n">403</div><div class="t">total loss, hire shall cease at 1200 UTC on the day of</div></div>
        <div class="r"><div class="n">404</div><div class="t">her loss or constructive total loss, and if missing, from</div></div>
        <div class="r"><div class="n">405</div><div class="t">1200 UTC on the date when last heard of, and any</div></div>
        <div class="r"><div class="n">406</div><div class="t">hire paid in advance and not earned shall be returned</div></div>
        <div class="r"><div class="n">407</div><div class="t">to the Charterers and payment of any hire due shall</div></div>
        <div class="r"><div class="n">408</div><div class="t">be deferred until the Vessel is reported safe.</div></div>
        <div class="r"><div class="n">409</div><div class="t h">11. Vessel’s Gear and Equipment</div></div>
        <div class="r"><div class="n">410</div><div class="t"><span class="b">(a) Regulations:</span> The Vessel’s cargo gear, if any, and</div></div>
        <div class="r"><div class="n">411</div><div class="t">any other related equipment shall comply with the law</div></div>
        <div class="r"><div class="n">412</div><div class="t">and national regulations of the countries to which the</div></div>
        <div class="r"><div class="n">413</div><div class="t">Vessel may be employed and the Owners shall ensure</div></div>
        <div class="r"><div class="n">414</div><div class="t">that the Vessel is at all times in possession of valid</div></div>
        <div class="r"><div class="n">415</div><div class="t">certificates to establish compliance with such regulations.</div></div>
        <div class="r"><div class="n">416</div><div class="t">If stevedores are not permitted to work due to failure of</div></div>
        <div class="r"><div class="n">417</div><div class="t">the Master and/or the Owners to comply with the</div></div>
        <div class="r"><div class="n">418</div><div class="t">aforementioned regulations or because the Vessel is not</div></div>
        <div class="r"><div class="n">419</div><div class="t">in possession of such valid certificates, then the</div></div>
        <div class="r"><div class="n">420</div><div class="t">Charterers may suspend hire for the time lost thereby</div></div>
        <div class="r"><div class="n">421</div><div class="t">and the Owners shall pay all expenses incurred incidental</div></div>
        <div class="r"><div class="n">422</div><div class="t">to and resulting from such failure. (See Clause 6(c)).</div></div>
        <div class="r"><div class="n">423</div><div class="t"><span class="b">(b) Breakdown of Vessel’s Gear:</span> The Owners shall</div></div>
        <div class="r"><div class="n">424</div><div class="t">exercise due diligence in ensuring that all cargo handling</div></div>
        <div class="r"><div class="n">425</div><div class="t">gear, including derricks/cranes/winches, if any, shall be</div></div>
        <div class="r"><div class="n">426</div><div class="t">kept in good working order. In the event of loss of time</div></div>
        <div class="r"><div class="n">427</div><div class="t">due to a breakdown of derrick(s), crane(s) or winch(es)</div></div>
        <div class="r"><div class="n">428</div><div class="t">for any period by reason of disablement or insufficient</div></div>
        <div class="r"><div class="n">429</div><div class="t">power, the hire shall be reduced for the actual time lost</div></div>
        <div class="r"><div class="n">430</div><div class="t">thereby during loading/discharging unless the lost time</div></div>
        <div class="r"><div class="n">431</div><div class="t">is caused by negligence of the Charterers or their</div></div>
        <div class="r"><div class="n">432</div><div class="t">servants. If the Charterers continue working by using</div></div>
        <div class="r"><div class="n">433</div><div class="t">shore-crane(s) the Vessel shall remain on hire and the</div></div>
        <div class="r"><div class="n">434</div><div class="t">Owners shall pay the cost of shore cranage to an</div></div>
        <div class="r"><div class="n">435</div><div class="t">amount not exceeding the amount of hire payable to</div></div>
        <div class="r"><div class="n">436</div><div class="t">the Owners for such period.</div></div>
        <div class="r"><div class="n">437</div><div class="t"><span class="b">(c) Suez and Panama Canal:</span> During the currency of</div></div>
        <div class="r"><div class="n">438</div><div class="t">this Charter Party the Vessel shall be equipped with all</div></div>
        <div class="r"><div class="n">439</div><div class="t">necessary fittings in good working order for Suez and</div></div>
        <div class="r"><div class="n">440</div><div class="t">Panama Canal transit.</div></div>
        <div class="r"><div class="n">441</div><div class="t"><span class="b">(d) Lighting:</span> The Vessel shall supply, free of expense</div></div>
        <div class="r"><div class="n">442</div><div class="t">to the Charterers, sufficient lighting on deck and in holds</div></div>
        <div class="r"><div class="n">443</div><div class="t">to permit 24 hour working.</div></div>
        <div class="r"><div class="n">444</div><div class="t"><span class="b">(e) Refrigeration:</span> The Owners shall exercise due</div></div>
        <div class="r"><div class="n">445</div><div class="t">diligence in ensuring that all reefer plugs and the</div></div>
        <div class="r"><div class="n">446</div><div class="t">Vessel’s generator(s) as described in PART III (Vessel’s</div></div>
        <div class="r"><div class="n">447</div><div class="t">Description) are maintained in good working order</div></div>
        <div class="r"><div class="n">448</div><div class="t">throughout the currency of this Charter Party.</div></div>
        <div class="r"><div class="n">449</div><div class="t h">12. Bunker Fuel</div></div>
        <div class="r"><div class="n">450</div><div class="t"><span class="b">(a) Quantity at Delivery/Redelivery:</span> The Vessel shall</div></div>
        <div class="r"><div class="n">451</div><div class="t">be delivered with about the quantity of fuels stated in</div></div>
        <div class="r"><div class="n">452</div><div class="t">Box 16 and, unless indicated to the contrary in Box 17,</div></div>
        <div class="r"><div class="n">453</div><div class="t">the Vessel shall be redelivered with about the same</div></div>
        <div class="r"><div class="n">454</div><div class="t">quantity, provided that the quantity of fuels at redelivery</div></div>
        <div class="r"><div class="n">455</div><div class="t">is at least sufficient to allow the Vessel to safely reach</div></div>
        <div class="r"><div class="n">456</div><div class="t">the nearest port at which fuels of the required type or</div></div>
        <div class="r"><div class="n">457</div><div class="t">better are available.</div></div>
        <div class="r"><div class="n">458</div><div class="t"><span class="b">(b) Bunkering prior to Delivery/Redelivery:</span> Provided</div></div>
        <div class="r"><div class="n">459</div><div class="t">that it can be accomplished at scheduled ports, without</div></div>
        <div class="r"><div class="n">460</div><div class="t">hindrance to the operation of the Vessel, and by prior</div></div>
        <div class="r"><div class="n">461</div><div class="t">arrangement between the parties, the Owners shall</div></div>
        <div class="r"><div class="n">462</div><div class="t">allow the Charterers to bunker for the account of the</div></div>
        <div class="r"><div class="n">463</div><div class="t">Charterers prior to delivery and the Charterers shall</div></div>
        <div class="r"><div class="n">464</div><div class="t">allow the Owners to bunker for the account of the</div></div>
        <div class="r"><div class="n">465</div><div class="t">Owners prior to redelivery.</div></div>
        <div class="r"><div class="n">466</div><div class="t"><span class="b">(c) Purchase Price:</span> <span class="s">The Charterers shall purchase the</span></div></div>
        <div class="r"><div class="n">467</div><div class="t"><span class="s">fuels on board on delivery at the price stated in Box 16</span></div></div>
        <div class="r"><div class="n">468</div><div class="t"><span class="s">and the Owners shall purchase the fuels on board on</span></div></div>
        <div class="r"><div class="n">469</div><div class="t"><span class="s">redelivery at the price stated in Box 17. The value of</span></div></div>
        <div class="r"><div class="n">470</div><div class="t"><span class="s">the fuels on delivery shall be paid together with the first</span></div></div>
        <div class="r"><div class="n">471</div><div class="t"><span class="s">instalment of hire. ( See Clause 27)</span></div></div>
        <div class="r"><div class="n">472</div><div class="t"><span class="b">(d) Bunkering:</span></div></div>
        <div class="r"><div class="n">473</div><div class="t">(i) The Charterers shall supply fuels of the specifi-</div></div>
        <div class="r"><div class="n">474</div><div class="t">cations and grades stated in Box 14. The fuels shall</div></div>
        <div class="r"><div class="n">475</div><div class="t">be of a stable and homogeneous nature and</div></div>
        <div class="r"><div class="n">476</div><div class="t">unless otherwise agreed in writing, shall comply</div></div>
        <div class="r"><div class="n">477</div><div class="t">with standard B.S.M.A 100:1989 or any subsequent</div></div>
        <div class="r"><div class="n">478</div><div class="t">amendments thereof. The Chief Engineer shall</div></div>
        <div class="r"><div class="n">479</div><div class="t">co-operate with the Charterers’ bunkering agents</div></div>
        <div class="r"><div class="n">480</div><div class="t">and fuel suppliers and comply with their require-</div></div>
        <div class="r"><div class="n">481</div><div class="t">ments during bunkering, including but not limited</div></div>
        <div class="r"><div class="n">482</div><div class="t">to checking, verifying and acknowledging</div></div>
        <div class="r"><div class="n">483</div><div class="t">sampling, readings or soundings, meters, etc.</div></div>
        <div class="r"><div class="n">484</div><div class="t">before, during and/or after delivery of fuels.</div></div>
        <div class="r"><div class="n">485</div><div class="t">(ii) During delivery a representative sample of each</div></div>
        <div class="r"><div class="n">486</div><div class="t">grade of fuels shall be drawn throughout the entire</div></div>
        <div class="r"><div class="n">487</div><div class="t">bunkering operation and that sample shall be</div></div>
        <div class="r"><div class="n">488</div><div class="t">thoroughly mixed and carefully divided into four</div></div>
    </div>
</div>

<!-- ================= PAGE 6: LINES 489-609 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">489</div><div class="t">(4) identical samples. The sample shall be drawn</div></div>
        <div class="r"><div class="n">490</div><div class="t">at a point as close as possible to the Vessel’s</div></div>
        <div class="r"><div class="n">491</div><div class="t">bunker manifold.</div></div>
        <div class="r"><div class="n">492</div><div class="t">(iii) The four (4) identical samples shall be securely</div></div>
        <div class="r"><div class="n">493</div><div class="t">sealed and provided with labels showing the</div></div>
        <div class="r"><div class="n">494</div><div class="t">Vessel’s name, identity of delivery facility, product</div></div>
        <div class="r"><div class="n">495</div><div class="t">name, delivery date and place and point of</div></div>
        <div class="r"><div class="n">496</div><div class="t">sampling and seal number, authenticated with the</div></div>
        <div class="r"><div class="n">497</div><div class="t">Vessel’s stamp and signed by the Suppliers’</div></div>
        <div class="r"><div class="n">498</div><div class="t">representative and the Master of the Vessel or</div></div>
        <div class="r"><div class="n">499</div><div class="t">his authorised representative. Two samples shall</div></div>
        <div class="r"><div class="n">500</div><div class="t">be retained by the Vessel and two by the</div></div>
        <div class="r"><div class="n">501</div><div class="t">Charterers or their representative.</div></div>
        <div class="r"><div class="n">502</div><div class="t">(iv) The Owners shall have the right to participate in</div></div>
        <div class="r"><div class="n">503</div><div class="t">a recognised fuel testing programme, in which</div></div>
        <div class="r"><div class="n">504</div><div class="t">case one of the two samples retained by the</div></div>
        <div class="r"><div class="n">505</div><div class="t">Vessel shall be forwarded for such testing. The</div></div>
        <div class="r"><div class="n">506</div><div class="t">cost of same shall be equally split between the</div></div>
        <div class="r"><div class="n">507</div><div class="t">Owners and the Charterers against presentation</div></div>
        <div class="r"><div class="n">508</div><div class="t">of original invoice and the result of the testing shall</div></div>
        <div class="r"><div class="n">509</div><div class="t">be shared between the parties. If any claim should</div></div>
        <div class="r"><div class="n">510</div><div class="t">arise in respect of the quality or specification or</div></div>
        <div class="r"><div class="n">511</div><div class="t">grades of the fuels supplied, the remaining</div></div>
        <div class="r"><div class="n">512</div><div class="t">samples of the fuels retained as aforesaid shall</div></div>
        <div class="r"><div class="n">513</div><div class="t">be analysed by a qualified and independent</div></div>
        <div class="r"><div class="n">514</div><div class="t">laboratory not identical to that performing the fuel</div></div>
        <div class="r"><div class="n">515</div><div class="t">testing programme above.</div></div>
        <div class="r"><div class="n">516</div><div class="t"><span class="b">(e) Liability:</span> The Charterers shall be liable for any loss</div></div>
        <div class="r"><div class="n">517</div><div class="t">or damage to the Owners or the Vessel caused by the</div></div>
        <div class="r"><div class="n">518</div><div class="t">supply of unsuitable fuels or fuels which do not comply</div></div>
        <div class="r"><div class="n">519</div><div class="t">with the specifications and grades set out in Box 14 and</div></div>
        <div class="r"><div class="n">520</div><div class="t">the Owners shall not be held liable for any reduction in</div></div>
        <div class="r"><div class="n">521</div><div class="t">the Vessel’s speed performance and/or increased</div></div>
        <div class="r"><div class="n">522</div><div class="t">bunker consumption nor for any time lost and any other</div></div>
        <div class="r"><div class="n">523</div><div class="t">consequences arising as a result of such supply.</div></div>
        <div class="r"><div class="n">524</div><div class="t"><span class="b">(f) BIMCO Fuel Sulphur Content Clause:</span></div></div>
        <div class="r"><div class="n">525</div><div class="t">Notwithstanding anything else contained in this Char-</div></div>
        <div class="r"><div class="n">526</div><div class="t">ter Party, the Charterers shall supply fuels of such speci-</div></div>
        <div class="r"><div class="n">527</div><div class="t">fications and grades to permit the Vessel, at all times,</div></div>
        <div class="r"><div class="n">528</div><div class="t">to meet the maximum sulphur content requirements of</div></div>
        <div class="r"><div class="n">529</div><div class="t">any emission control zone when the Vessel is trading</div></div>
        <div class="r"><div class="n">530</div><div class="t">within that zone.</div></div>
        <div class="r"><div class="n">531</div><div class="t">The Charterers shall indemnify, defend and hold</div></div>
        <div class="r"><div class="n">532</div><div class="t">harmless the Owners in respect of any loss, liability,</div></div>
        <div class="r"><div class="n">533</div><div class="t">delay, fines, costs or expenses arising or resulting from</div></div>
        <div class="r"><div class="n">534</div><div class="t">the Charterers’ failure to comply with this Clause.</div></div>
        <div class="r"><div class="n">535</div><div class="t">For the purpose of this Clause, “emission control zone”</div></div>
        <div class="r"><div class="n">536</div><div class="t">shall mean zones as stipulated in MARPOL Annex VI</div></div>
        <div class="r"><div class="n">537</div><div class="t">and/or zones regulated by regional and/or national</div></div>
        <div class="r"><div class="n">538</div><div class="t">authorities such as, but not limited to, the EU and the</div></div>
        <div class="r"><div class="n">539</div><div class="t">US Environmental Protection Agency.</div></div>
        <div class="r"><div class="n">540</div><div class="t h">13. Master</div></div>
        <div class="r"><div class="n">541</div><div class="t">The Master shall be conversant with the English</div></div>
        <div class="r"><div class="n">542</div><div class="t">language and, although appointed by the Owners, shall</div></div>
        <div class="r"><div class="n">543</div><div class="t">at all times during the currency of this Charter Party be</div></div>
        <div class="r"><div class="n">544</div><div class="t">under the orders and directions of the Charterers as</div></div>
        <div class="r"><div class="n">545</div><div class="t">regards employment, agency or other arrangements.</div></div>
        <div class="r"><div class="n">546</div><div class="t">The Master shall prosecute all voyages with due</div></div>
        <div class="r"><div class="n">547</div><div class="t">dispatch and supervise loading and discharging</div></div>
        <div class="r"><div class="n">548</div><div class="t">operations to ensure that the seaworthiness of the</div></div>
        <div class="r"><div class="n">549</div><div class="t">Vessel is not affected.</div></div>
        <div class="r"><div class="n">550</div><div class="t">The Charterers recognize the principles stated in IMO</div></div>
        <div class="r"><div class="n">551</div><div class="t">Resolution A.443(XI) as regards maritime safety and</div></div>
        <div class="r"><div class="n">552</div><div class="t">protection of the marine environment and shall not</div></div>
        <div class="r"><div class="n">553</div><div class="t">prevent the Master from taking any decision in this</div></div>
        <div class="r"><div class="n">554</div><div class="t">respect which in his professional judgement is</div></div>
        <div class="r"><div class="n">555</div><div class="t">necessary.</div></div>
        <div class="r"><div class="n">556</div><div class="t">The Charterers may supply the Master with weather</div></div>
        <div class="r"><div class="n">557</div><div class="t">routeing information during the currency of this Charter</div></div>
        <div class="r"><div class="n">558</div><div class="t">Party. In this event the Master shall comply with the</div></div>
        <div class="r"><div class="n">559</div><div class="t">reporting procedure of the Charterers’ weather routing</div></div>
        <div class="r"><div class="n">560</div><div class="t">service.</div></div>
        <div class="r"><div class="n">561</div><div class="t h">14. Charterers’ Requirements</div></div>
        <div class="r"><div class="n">562</div><div class="t"><span class="b">(a) Plans:</span> The Owners shall, if the Charterers so</div></div>
        <div class="r"><div class="n">563</div><div class="t">request, furnish the Charterers with the following</div></div>
        <div class="r"><div class="n">564</div><div class="t">documents in English:</div></div>
        <div class="r"><div class="n">565</div><div class="t">(i) General Arrangement Plan</div></div>
        <div class="r"><div class="n">566</div><div class="t">(ii) Capacity Plan</div></div>
        <div class="r"><div class="n">567</div><div class="t">(iii) Container Stowage Plan</div></div>
        <div class="r"><div class="n">568</div><div class="t">(iv) Manual(s) for Lashing and Securing of Containers/</div></div>
        <div class="r"><div class="n">569</div><div class="t">Cargo on Deck and (where the Vessel is not</div></div>
        <div class="r"><div class="n">570</div><div class="t">cellular) Under-Deck. Such Manual(s) shall be</div></div>
        <div class="r"><div class="n">571</div><div class="t">approved by the Vessel’s Classification Society</div></div>
        <div class="r"><div class="n">572</div><div class="t">(v) Trim and Stability Book</div></div>
        <div class="r"><div class="n">573</div><div class="t">(vi) Hydrostatic Curves Plan</div></div>
        <div class="r"><div class="n">574</div><div class="t">(vii) Loading Scale</div></div>
        <div class="r"><div class="n">575</div><div class="t">(viii) Tank Plan</div></div>
        <div class="r"><div class="n">576</div><div class="t">and any other operational documents that the</div></div>
        <div class="r"><div class="n">577</div><div class="t">Charterers may reasonably request and which are</div></div>
        <div class="r"><div class="n">578</div><div class="t">necessary for the safe and efficient operation of the</div></div>
        <div class="r"><div class="n">579</div><div class="t">Vessel. All documents received by the Charterers shall</div></div>
        <div class="r"><div class="n">580</div><div class="t">be returned to the Owners on redelivery.</div></div>
        <div class="r"><div class="n">581</div><div class="t"><span class="b">(b) Flag, Funnel and Name:</span> The Charterers, if required,</div></div>
        <div class="r"><div class="n">582</div><div class="t">shall be allowed to fly their house flag, paint the funnel</div></div>
        <div class="r"><div class="n">583</div><div class="t">in the Charterers’ colours and/or the name of the Line on</div></div>
        <div class="r"><div class="n">584</div><div class="t">the Vessel’s side, change the Vessel’s name, subject to</div></div>
        <div class="r"><div class="n">585</div><div class="t">the authorities’ approval, all during the currency of this</div></div>
        <div class="r"><div class="n">586</div><div class="t">Charter Party. If the Charterers elect to exercise any or</div></div>
        <div class="r"><div class="n">587</div><div class="t">all of these options all alterations necessary shall be</div></div>
        <div class="r"><div class="n">588</div><div class="t">effected during the Charterers’ time and at the Charterers’</div></div>
        <div class="r"><div class="n">589</div><div class="t">expense. Unless the Owners elect to waive this</div></div>
        <div class="r"><div class="n">590</div><div class="t">requirement or enter into an alternative agreement with</div></div>
        <div class="r"><div class="n">591</div><div class="t">the Charterers, the Vessel shall be returned to its</div></div>
        <div class="r"><div class="n">592</div><div class="t">condition prior to the commencement of this Charter Party</div></div>
        <div class="r"><div class="n">593</div><div class="t">at the Charterers’ expense before redelivery.</div></div>
        <div class="r"><div class="n">594</div><div class="t"><span class="b">(c) Ballast Warranty:</span> The Owners warrant that the</div></div>
        <div class="r"><div class="n">595</div><div class="t">Vessel is capable of operating under this Charter Party</div></div>
        <div class="r"><div class="n">596</div><div class="t">in ballast without requiring any solid ballast but using</div></div>
        <div class="r"><div class="n">597</div><div class="t">fuel and water ballast only.</div></div>
        <div class="r"><div class="n">598</div><div class="t"><span class="b">(d) Logs:</span> The Owners shall maintain full deck, engine</div></div>
        <div class="r"><div class="n">599</div><div class="t">room and, where appropriate, refrigeration logs in</div></div>
        <div class="r"><div class="n">600</div><div class="t">English during the currency of this Charter Party and</div></div>
        <div class="r"><div class="n">601</div><div class="t">the Charterers shall have full access to all the Vessel’s</div></div>
        <div class="r"><div class="n">602</div><div class="t">logs, rough and official, covering this period. The Owners</div></div>
        <div class="r"><div class="n">603</div><div class="t">undertake to produce copies of all such documentation</div></div>
        <div class="r"><div class="n">604</div><div class="t">promptly upon request of the Charterers.</div></div>
        <div class="r"><div class="n">605</div><div class="t"><span class="b">(e) Witnesses:</span> The Owners shall endeavour to assist</div></div>
        <div class="r"><div class="n">606</div><div class="t">the Charterers to trace witnesses as may be requested</div></div>
        <div class="r"><div class="n">607</div><div class="t">by the Charterers, to give testimony in connection with</div></div>
        <div class="r"><div class="n">608</div><div class="t">matters arising in relation to this Charter Party, at the</div></div>
        <div class="r"><div class="n">609</div><div class="t">Charterers’ expense.</div></div>
    </div>
</div>

<!-- ================= PAGE 7: LINES 610-732 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">610</div><div class="t"><span class="b">(f) Replacement of Master and Officers:</span> If the</div></div>
        <div class="r"><div class="n">611</div><div class="t">Charterers shall have reason to be dissatisfied with the</div></div>
        <div class="r"><div class="n">612</div><div class="t">conduct of the Master or Officers, the Owners shall, on</div></div>
        <div class="r"><div class="n">613</div><div class="t">receiving particulars of the complaint, investigate same</div></div>
        <div class="r"><div class="n">614</div><div class="t">and, if necessary, replace the offending party(ies) at</div></div>
        <div class="r"><div class="n">615</div><div class="t">their expense.</div></div>
        <div class="r"><div class="n">616</div><div class="t"><span class="b">(g) Supercargo, Communication Facilities and</span></div></div>
        <div class="r"><div class="n">617</div><div class="t"><span class="b">Victualling:</span> The Master shall:</div></div>
        <div class="r"><div class="n">618</div><div class="t">(i) provide and maintain a clean and adequate room</div></div>
        <div class="r"><div class="n">619</div><div class="t">for the Charterers’ supercargo, if any, furnished to</div></div>
        <div class="r"><div class="n">620</div><div class="t">the same standard as the Officers’ accommodation.</div></div>
        <div class="r"><div class="n">621</div><div class="t">The Supercargo shall be victualled with the</div></div>
        <div class="r"><div class="n">622</div><div class="t">Vessel’s Officers. The Supercargo shall be on</div></div>
        <div class="r"><div class="n">623</div><div class="t">board at the risk and expense of the Charterers</div></div>
        <div class="r"><div class="n">624</div><div class="t">and both the Charterers and the Supercargo shall</div></div>
        <div class="r"><div class="n">625</div><div class="t">sign the customary indemnity forms before the</div></div>
        <div class="r"><div class="n">626</div><div class="t">Supercargo boards the Vessel.</div></div>
        <div class="r"><div class="n">627</div><div class="t">(ii) permit the Charterers’ use of the Vessel’s</div></div>
        <div class="r"><div class="n">628</div><div class="t">communication facilities.</div></div>
        <div class="r"><div class="n">629</div><div class="t">(iii) when requested by the Charterers or their agents,</div></div>
        <div class="r"><div class="n">630</div><div class="t">victual other officials and servants of the</div></div>
        <div class="r"><div class="n">631</div><div class="t">Charterers.</div></div>
        <div class="r"><div class="n">632</div><div class="t">The Charterers shall pay to the Owners the lumpsum</div></div>
        <div class="r"><div class="n">633</div><div class="t">covering the expenses listed in sub-clauses (i), (ii) and</div></div>
        <div class="r"><div class="n">634</div><div class="t">(iii) above as agreed in Box 29.</div></div>
        <div class="r"><div class="n">635</div><div class="t"><span class="b">(h) Representation:</span> Expenses for representation</div></div>
        <div class="r"><div class="n">636</div><div class="t">incurred by the Master for the Charterers’ account and</div></div>
        <div class="r"><div class="n">637</div><div class="t">benefit shall be settled by the Charterers’ payment of</div></div>
        <div class="r"><div class="n">638</div><div class="t">the lumpsum stated in Box 29. The Charterers shall</div></div>
        <div class="r"><div class="n">639</div><div class="t">indemnify the Owners against all consequences and/</div></div>
        <div class="r"><div class="n">640</div><div class="t">or liabilities including customs fines which may result</div></div>
        <div class="r"><div class="n">641</div><div class="t">from such representation.</div></div>
        <div class="r"><div class="n">642</div><div class="t"><span class="b">(i) Sub-Letting:</span> Subject to the prior consent of the</div></div>
        <div class="r"><div class="n">643</div><div class="t">Owners, which shall not be unreasonably withheld, the</div></div>
        <div class="r"><div class="n">644</div><div class="t">Charterers shall have the right to sub-let all or part of</div></div>
        <div class="r"><div class="n">645</div><div class="t">the Vessel whilst remaining responsible to the Owners</div></div>
        <div class="r"><div class="n">646</div><div class="t">for the performance of this Charter Party.</div></div>
        <div class="r"><div class="n">647</div><div class="t"><span class="b">(j) Inspections:</span> The Charterers shall, upon giving</div></div>
        <div class="r"><div class="n">648</div><div class="t">reasonable notice, have the right to a superficial</div></div>
        <div class="r"><div class="n">649</div><div class="t">inspection of the Vessel in their time and the Master</div></div>
        <div class="r"><div class="n">650</div><div class="t">shall within reason co-operate with the Charterers to</div></div>
        <div class="r"><div class="n">651</div><div class="t">facilitate their inspection of the Vessel. The Charterers</div></div>
        <div class="r"><div class="n">652</div><div class="t">shall pay for any and all expenses associated with such</div></div>
        <div class="r"><div class="n">653</div><div class="t">inspection and the Owners shall be entitled to receive</div></div>
        <div class="r"><div class="n">654</div><div class="t">a copy of the report.</div></div>
        <div class="r"><div class="n">655</div><div class="t"><span class="b">(k) Substitution and Sub-Contracting:</span> Unless the</div></div>
        <div class="r"><div class="n">656</div><div class="t">Charterers’ prior consent be obtained in writing, which</div></div>
        <div class="r"><div class="n">657</div><div class="t">shall not be unreasonably withheld, the Owners may not:</div></div>
        <div class="r"><div class="n">658</div><div class="t">(i) substitute any other vessel for that named herein,</div></div>
        <div class="r"><div class="n">659</div><div class="t">even though it might be of identical specification,</div></div>
        <div class="r"><div class="n">660</div><div class="t">before, at the beginning of or throughout the</div></div>
        <div class="r"><div class="n">661</div><div class="t">currency of this Charter Party or,</div></div>
        <div class="r"><div class="n">662</div><div class="t">(ii) throughout the currency of this Charter Party</div></div>
        <div class="r"><div class="n">663</div><div class="t">change the management of the Vessel. In the</div></div>
        <div class="r"><div class="n">664</div><div class="t">event of any sub-contracting the Owners shall</div></div>
        <div class="r"><div class="n">665</div><div class="t">remain responsible for the performance of this</div></div>
        <div class="r"><div class="n">666</div><div class="t">Charter Party or,</div></div>
        <div class="r"><div class="n">667</div><div class="t">(iii) change the flag of the Vessel.</div></div>
        <div class="r"><div class="n">668</div><div class="t"><span class="b">(l) Laid-Up Returns:</span> At the written request of the</div></div>
        <div class="r"><div class="n">669</div><div class="t">Charterers, the Owners shall at any time provide an</div></div>
        <div class="r"><div class="n">670</div><div class="t">estimate of any economies which may be possible in</div></div>
        <div class="r"><div class="n">671</div><div class="t">the event of laying up the Vessel. The Charterers shall</div></div>
        <div class="r"><div class="n">672</div><div class="t">then have the right to order the laying-up of the Vessel</div></div>
        <div class="r"><div class="n">673</div><div class="t">at any time and for any period of time at a safe berth or</div></div>
        <div class="r"><div class="n">674</div><div class="t">safe place in their option, and in the event of such laying</div></div>
        <div class="r"><div class="n">675</div><div class="t">up the Owners shall promptly take reasonable steps to</div></div>
        <div class="r"><div class="n">676</div><div class="t">effect all the economies in operating costs. The laying-</div></div>
        <div class="r"><div class="n">677</div><div class="t">up port or place and laid-up arrangements shall be</div></div>
        <div class="r"><div class="n">678</div><div class="t">subject to approval by the Owners’ insurers. Laying-up</div></div>
        <div class="r"><div class="n">679</div><div class="t">preparation and reactivation cost, and all other</div></div>
        <div class="r"><div class="n">680</div><div class="t">expenses incurred, including, but not limited to,</div></div>
        <div class="r"><div class="n">681</div><div class="t">underwater cleaning and repainting of the hull, shall be</div></div>
        <div class="r"><div class="n">682</div><div class="t">for the Charterers’ account. The Charterers shall give</div></div>
        <div class="r"><div class="n">683</div><div class="t">sufficient notice of their intention in this respect to enable</div></div>
        <div class="r"><div class="n">684</div><div class="t">the Owners to make necessary arrangements for</div></div>
        <div class="r"><div class="n">685</div><div class="t">decommissioning and recommissioning. The Owners</div></div>
        <div class="r"><div class="n">686</div><div class="t">must give prompt credit to the Charterers for all</div></div>
        <div class="r"><div class="n">687</div><div class="t">economies achieved.</div></div>
        <div class="r"><div class="n">688</div><div class="t">Any returns of premium or calls payable to the Owners</div></div>
        <div class="r"><div class="n">689</div><div class="t">by reason of the Vessel remaining within the confines</div></div>
        <div class="r"><div class="n">690</div><div class="t">of any port area in excess of any minimum period</div></div>
        <div class="r"><div class="n">691</div><div class="t">provided for in the Owners’ insurance policies shall be</div></div>
        <div class="r"><div class="n">692</div><div class="t">remitted to the Charterers upon receipt by the Owners,</div></div>
        <div class="r"><div class="n">693</div><div class="t">provided the Vessel was on hire for the full period,</div></div>
        <div class="r"><div class="n">694</div><div class="t">otherwise such return shall be shared pro rata between</div></div>
        <div class="r"><div class="n">695</div><div class="t">the Owners and the Charterers according to the</div></div>
        <div class="r"><div class="n">696</div><div class="t">proportion of qualifying time on and off hire.</div></div>
        <div class="r"><div class="n">697</div><div class="t h">15. Owners’ Requirements</div></div>
        <div class="r"><div class="n">698</div><div class="t"><span class="b">(a) Maintenance:</span> Without prejudice to the provisions</div></div>
        <div class="r"><div class="n">699</div><div class="t">of Clause 9(a)(i), the Owners have the right to take the</div></div>
        <div class="r"><div class="n">700</div><div class="t">Vessel out of service at any time for emergency repairs,</div></div>
        <div class="r"><div class="n">701</div><div class="t">and by prior arrangement with the Charterers for routine</div></div>
        <div class="r"><div class="n">702</div><div class="t">maintenance, including drydocking. The Owners shall</div></div>
        <div class="r"><div class="n">703</div><div class="t">endeavour to accommodate the Charterers’ requirements</div></div>
        <div class="r"><div class="n">704</div><div class="t">in determining the timing of such maintenance and the</div></div>
        <div class="r"><div class="n">705</div><div class="t">Charterers shall endeavour to accommodate the Owners’</div></div>
        <div class="r"><div class="n">706</div><div class="t">choice of location for maintenance.</div></div>
        <div class="r"><div class="n">707</div><div class="t"><span class="b">(b) General Average:</span> General average shall be</div></div>
        <div class="r"><div class="n">708</div><div class="t">adjusted at the place as indicated in Box 33 according</div></div>
        <div class="r"><div class="n">709</div><div class="t">to the York-Antwerp Rules 1994.</div></div>
        <div class="r"><div class="n">710</div><div class="t"><span class="b">(c) Salvage:</span> All salvage and assistance to other</div></div>
        <div class="r"><div class="n">711</div><div class="t">vessels shall be for the Owners’ and the Charterers’</div></div>
        <div class="r"><div class="n">712</div><div class="t">equal benefit after deducting the Master’s and Crew’s</div></div>
        <div class="r"><div class="n">713</div><div class="t">proportion and all legal and other expenses including</div></div>
        <div class="r"><div class="n">714</div><div class="t">hire paid under this Charter Party for time lost in the</div></div>
        <div class="r"><div class="n">715</div><div class="t">salvage, damage to the Vessel and fuel consumed. The</div></div>
        <div class="r"><div class="n">716</div><div class="t">Charterers shall be bound by all measures taken by</div></div>
        <div class="r"><div class="n">717</div><div class="t">the Owners in order to secure payment of salvage and</div></div>
        <div class="r"><div class="n">718</div><div class="t">to settle its amount.</div></div>
        <div class="r"><div class="n">719</div><div class="t"><span class="b">(d) Liens:</span> The Charterers warrant that they will not</div></div>
        <div class="r"><div class="n">720</div><div class="t">suffer, nor permit to be continued, any lien or</div></div>
        <div class="r"><div class="n">721</div><div class="t">encumbrance incurred by them or their agents, which</div></div>
        <div class="r"><div class="n">722</div><div class="t">might have priority over the title and interest of the</div></div>
        <div class="r"><div class="n">723</div><div class="t">Owners in the Vessel. In no event shall the Charterers</div></div>
        <div class="r"><div class="n">724</div><div class="t">procure, nor permit to be procured, for the Vessel any</div></div>
        <div class="r"><div class="n">725</div><div class="t">supplies, necessaries or services without previously</div></div>
        <div class="r"><div class="n">726</div><div class="t">obtaining a statement, signed by an authorised</div></div>
        <div class="r"><div class="n">727</div><div class="t">representative of the furnisher thereof, acknowledging</div></div>
        <div class="r"><div class="n">728</div><div class="t">that such supplies, necessaries or services are being</div></div>
        <div class="r"><div class="n">729</div><div class="t">furnished on the credit of the Charterers and not on the</div></div>
        <div class="r"><div class="n">730</div><div class="t">credit of the Vessel or of the Owners and that the</div></div>
        <div class="r"><div class="n">731</div><div class="t">furnisher claims no maritime lien on the Vessel therefor.</div></div>
        <div class="r"><div class="n">732</div><div class="t">The Owners shall have a lien on all shipped cargo and/</div></div>
    </div>
</div>

<!-- ================= PAGE 8: LINES 733-855 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">733</div><div class="t">or containers before or after discharge and on all sub-</div></div>
        <div class="r"><div class="n">734</div><div class="t">freights and/or sub-hire including deadfreight and</div></div>
        <div class="r"><div class="n">735</div><div class="t">demurrage, for any amount due under this Charter Party</div></div>
        <div class="r"><div class="n">736</div><div class="t">including but not limited to unpaid charter hire,</div></div>
        <div class="r"><div class="n">737</div><div class="t">unreimbursed Charterers’ expenses initially paid by the</div></div>
        <div class="r"><div class="n">738</div><div class="t">Owners, and contributions in general average properly</div></div>
        <div class="r"><div class="n">739</div><div class="t">due.</div></div>
        <div class="r"><div class="n">740</div><div class="t h">16. Sundry Matters</div></div>
        <div class="r"><div class="n">741</div><div class="t"><span class="b">(a) Watchmen:</span> The cost of compulsory shore</div></div>
        <div class="r"><div class="n">742</div><div class="t">gangway watchmen shall be borne by the Charterers</div></div>
        <div class="r"><div class="n">743</div><div class="t">throughout the currency of this Charter Party.</div></div>
        <div class="r"><div class="n">744</div><div class="t"><span class="b">(b) Compulsory Garbage Removal:</span> Compulsory</div></div>
        <div class="r"><div class="n">745</div><div class="t">garbage removal costs shall be borne by the Charterers</div></div>
        <div class="r"><div class="n">746</div><div class="t">unless garbage is actually discharged from the Vessel.</div></div>
        <div class="r"><div class="n">747</div><div class="t"><span class="b">(c) Stowaways:</span></div></div>
        <div class="r"><div class="n">748</div><div class="t">(i) The Charterers shall exercise due care and</div></div>
        <div class="r"><div class="n">749</div><div class="t">diligence in preventing stowaways from gaining</div></div>
        <div class="r"><div class="n">750</div><div class="t">access to the Vessel by means of secreting away</div></div>
        <div class="r"><div class="n">751</div><div class="t">in cargo or containers shipped by the Charterers.</div></div>
        <div class="r"><div class="n">752</div><div class="t">(ii) If, despite the exercise of due care and diligence</div></div>
        <div class="r"><div class="n">753</div><div class="t">by the Charterers, stowaways have gained access</div></div>
        <div class="r"><div class="n">754</div><div class="t">to the Vessel by means of secreting away in the</div></div>
        <div class="r"><div class="n">755</div><div class="t">cargo and/or containers shipped by the Charterers,</div></div>
        <div class="r"><div class="n">756</div><div class="t">this shall amount to breach of this Charter Party</div></div>
        <div class="r"><div class="n">757</div><div class="t">for the consequences of which the Charterers shall</div></div>
        <div class="r"><div class="n">758</div><div class="t">be liable and shall hold the Owners harmless and</div></div>
        <div class="r"><div class="n">759</div><div class="t">shall keep them indemnified against all claims</div></div>
        <div class="r"><div class="n">760</div><div class="t">whatsoever which may arise and be made against</div></div>
        <div class="r"><div class="n">761</div><div class="t">them. Furthermore, all time lost and all expenses</div></div>
        <div class="r"><div class="n">762</div><div class="t">whatsoever and howsoever incurred, including</div></div>
        <div class="r"><div class="n">763</div><div class="t">fines, shall be for the Charterers’ account and the</div></div>
        <div class="r"><div class="n">764</div><div class="t">Vessel shall remain on hire.</div></div>
        <div class="r"><div class="n">765</div><div class="t">(iii) Should the Vessel be arrested as a result of the</div></div>
        <div class="r"><div class="n">766</div><div class="t">Charterers’ breach of this Charter Party according</div></div>
        <div class="r"><div class="n">767</div><div class="t">to sub-clause (ii) above, the Charterers shall take</div></div>
        <div class="r"><div class="n">768</div><div class="t">all reasonable steps to secure that within a</div></div>
        <div class="r"><div class="n">769</div><div class="t">reasonable time, the Vessel is released and at</div></div>
        <div class="r"><div class="n">770</div><div class="t">their expense post bail or other security to obtain</div></div>
        <div class="r"><div class="n">771</div><div class="t">release of the Vessel.</div></div>
        <div class="r"><div class="n">772</div><div class="t">(iv) If, despite the exercise of due care and diligence</div></div>
        <div class="r"><div class="n">773</div><div class="t">of the Owners, stowaways have gained access</div></div>
        <div class="r"><div class="n">774</div><div class="t">to the Vessel by means of other than secreting</div></div>
        <div class="r"><div class="n">775</div><div class="t">away in the cargo and/or containers shipped by</div></div>
        <div class="r"><div class="n">776</div><div class="t">the Charterers, all time lost and all expenses</div></div>
        <div class="r"><div class="n">777</div><div class="t">whatsoever and howsoever incurred, including</div></div>
        <div class="r"><div class="n">778</div><div class="t">fines, shall be for the Owners’ account.</div></div>
        <div class="r"><div class="n">779</div><div class="t">(v) Should the Vessel be arrested as a result of</div></div>
        <div class="r"><div class="n">780</div><div class="t">stowaways having gained access to the Vessel</div></div>
        <div class="r"><div class="n">781</div><div class="t">by means other than secreting away in the cargo</div></div>
        <div class="r"><div class="n">782</div><div class="t">and/or containers shipped by the Charterers, the</div></div>
        <div class="r"><div class="n">783</div><div class="t">Owners shall take all reasonable steps to secure</div></div>
        <div class="r"><div class="n">784</div><div class="t">that within a reasonable time, the Vessel is</div></div>
        <div class="r"><div class="n">785</div><div class="t">released and at their expense post bail or other</div></div>
        <div class="r"><div class="n">786</div><div class="t">security to obtain release of the Vessel.</div></div>
        <div class="r"><div class="n">787</div><div class="t"><span class="b">(d) On/Off Hire Surveys:</span> Joint on and off hire surveys</div></div>
        <div class="r"><div class="n">788</div><div class="t">shall be conducted by mutually acceptable surveyors</div></div>
        <div class="r"><div class="n">789</div><div class="t">at the Places of Delivery and Redelivery, respectively.</div></div>
        <div class="r"><div class="n">790</div><div class="t">The on hire survey shall be conducted in the Charterers’</div></div>
        <div class="r"><div class="n">791</div><div class="t">time. The off hire survey shall be in the Owners’ time</div></div>
        <div class="r"><div class="n">792</div><div class="t">unless conducted simultaneously with the Charterers’</div></div>
        <div class="r"><div class="n">793</div><div class="t">operations.</div></div>
        <div class="r"><div class="n">794</div><div class="t">Both surveys shall cover the condition of the Vessel</div></div>
        <div class="r"><div class="n">795</div><div class="t">and her equipment as well as quantities of fuels</div></div>
        <div class="r"><div class="n">796</div><div class="t">remaining on board. The Owners shall instruct the</div></div>
        <div class="r"><div class="n">797</div><div class="t">Master to co-operate with the surveyors in conducting</div></div>
        <div class="r"><div class="n">798</div><div class="t">such surveys. The cost of on/off hire surveys shall be</div></div>
        <div class="r"><div class="n">799</div><div class="t">equally shared by the Owners and the Charterers.</div></div>
        <div class="r"><div class="n">800</div><div class="t"><span class="b">(e) Sub-Contractors:</span> In this Charter Party the term</div></div>
        <div class="r"><div class="n">801</div><div class="t">“sub-contractor” shall mean sub-contractors and their</div></div>
        <div class="r"><div class="n">802</div><div class="t">respective servants and agents.</div></div>
        <div class="r"><div class="n">803</div><div class="t"><span class="b">(f) Anti-Drug Clause:</span></div></div>
        <div class="r"><div class="n">804</div><div class="t">The Charterers warrant to exercise the highest degree</div></div>
        <div class="r"><div class="n">805</div><div class="t">of care and diligence in preventing unmanifested</div></div>
        <div class="r"><div class="n">806</div><div class="t">narcotic drugs and/or any other illegal substances being</div></div>
        <div class="r"><div class="n">807</div><div class="t">loaded or concealed on board the Vessel.</div></div>
        <div class="r"><div class="n">808</div><div class="t">Non-compliance with the provisions of this Clause shall</div></div>
        <div class="r"><div class="n">809</div><div class="t">amount to breach of warranty for the consequences</div></div>
        <div class="r"><div class="n">810</div><div class="t">of which the Charterers shall be liable and shall hold</div></div>
        <div class="r"><div class="n">811</div><div class="t">the Owners, the Master and the crew of the Vessel</div></div>
        <div class="r"><div class="n">812</div><div class="t">harmless and shall keep them indemnified against all</div></div>
        <div class="r"><div class="n">813</div><div class="t">claims whatsoever which may arise and be made</div></div>
        <div class="r"><div class="n">814</div><div class="t">against them individually or jointly. Furthermore, all</div></div>
        <div class="r"><div class="n">815</div><div class="t">time lost and all expenses incurred, including fines,</div></div>
        <div class="r"><div class="n">816</div><div class="t">as a result of the Charterers’ breach of the provisions</div></div>
        <div class="r"><div class="n">817</div><div class="t">of this Clause shall be for the Charterers’ account and</div></div>
        <div class="r"><div class="n">818</div><div class="t">the Vessel shall remain on hire.</div></div>
        <div class="r"><div class="n">819</div><div class="t">Should the Vessel be arrested as a result of the</div></div>
        <div class="r"><div class="n">820</div><div class="t">Charterers’ non-compliance with the provisions of this</div></div>
        <div class="r"><div class="n">821</div><div class="t">Clause, the Charterers shall at their expense take all</div></div>
        <div class="r"><div class="n">822</div><div class="t">reasonable steps to secure that within a reasonable</div></div>
        <div class="r"><div class="n">823</div><div class="t">time the Vessel is released and at their expense post</div></div>
        <div class="r"><div class="n">824</div><div class="t">bail to secure release of the Vessel.</div></div>
        <div class="r"><div class="n">825</div><div class="t">The Owners shall remain responsible for all time lost</div></div>
        <div class="r"><div class="n">826</div><div class="t">and all expenses incurred, including fines, in the event</div></div>
        <div class="r"><div class="n">827</div><div class="t">that unmanifested narcotic drugs and other illegal</div></div>
        <div class="r"><div class="n">828</div><div class="t">substances are found in the possession or effects of</div></div>
        <div class="r"><div class="n">829</div><div class="t">the Vessel’s personnel.</div></div>
        <div class="r"><div class="n">830</div><div class="t"><span class="b">(g) BIMCO Double Banking Clause:</span></div></div>
        <div class="r"><div class="n">831</div><div class="t">(i) The Charterers shall have the right, where and</div></div>
        <div class="r"><div class="n">832</div><div class="t">when it is customary and safe for vessels of</div></div>
        <div class="r"><div class="n">833</div><div class="t">similar size and type to do so, to order the Vessel</div></div>
        <div class="r"><div class="n">834</div><div class="t">to go, lie or remain alongside another vessel or</div></div>
        <div class="r"><div class="n">835</div><div class="t">vessels of any size or description whatsoever or</div></div>
        <div class="r"><div class="n">836</div><div class="t">to order such vessels to come and remain</div></div>
        <div class="r"><div class="n">837</div><div class="t">alongside at such safe dock, wharf, anchorage</div></div>
        <div class="r"><div class="n">838</div><div class="t">or other place for transhipment, loading or</div></div>
        <div class="r"><div class="n">839</div><div class="t">discharging of cargo and/or bunkering.</div></div>
        <div class="r"><div class="n">840</div><div class="t">(ii) The Charterers shall pay for and provide such</div></div>
        <div class="r"><div class="n">841</div><div class="t">assistance and equipment as may be required to</div></div>
        <div class="r"><div class="n">842</div><div class="t">enable any of the operations mentioned in this</div></div>
        <div class="r"><div class="n">843</div><div class="t">Clause 16(g) safely to be completed and shall give</div></div>
        <div class="r"><div class="n">844</div><div class="t">the Owners such advance notice as they reason-</div></div>
        <div class="r"><div class="n">845</div><div class="t">ably can of the details of any such operations.</div></div>
        <div class="r"><div class="n">846</div><div class="t">(iii) Without prejudice to the generality of</div></div>
        <div class="r"><div class="n">847</div><div class="t">the Charterers’ rights under Clauses 16 (g)(i) and (ii),</div></div>
        <div class="r"><div class="n">848</div><div class="t">it is expressly agreed that the Master shall have</div></div>
        <div class="r"><div class="n">849</div><div class="t">the right to refuse to allow the Vessel to perform</div></div>
        <div class="r"><div class="n">850</div><div class="t">as provided in Clauses 16 (g)(i) and (ii) if in his</div></div>
        <div class="r"><div class="n">851</div><div class="t">reasonable opinion it is not safe so to do.</div></div>
        <div class="r"><div class="n">852</div><div class="t">(iv) The Owners shall be entitled to insure any</div></div>
        <div class="r"><div class="n">853</div><div class="t">deductible under the Vessel’s hull policy and the</div></div>
        <div class="r"><div class="n">854</div><div class="t">Charterers shall reimburse the Owners any</div></div>
        <div class="r"><div class="n">855</div><div class="t">additional premium(s) required by the Vessel’s</div></div>
    </div>
</div>

<!-- ================= PAGE 9: LINES 856-978 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">856</div><div class="t">Underwriters and/or the cost of insuring any</div></div>
        <div class="r"><div class="n">857</div><div class="t">deductible under the Vessel’s hull policy.</div></div>
        <div class="r"><div class="n">858</div><div class="t">(v) The Charterers shall further indemnify the Owners</div></div>
        <div class="r"><div class="n">859</div><div class="t">for any costs, damage and liabilities resulting from</div></div>
        <div class="r"><div class="n">860</div><div class="t">such operation. The Vessel shall remain on hire</div></div>
        <div class="r"><div class="n">861</div><div class="t">for any time lost including periods for repairs as</div></div>
        <div class="r"><div class="n">862</div><div class="t">a result of such operation.</div></div>
        <div class="r"><div class="n">863</div><div class="t"><span class="b">(h) Damage to Vessel/Equipment:</span></div></div>
        <div class="r"><div class="n">864</div><div class="t">(i) Notwithstanding anything contained herein to the</div></div>
        <div class="r"><div class="n">865</div><div class="t">contrary, when caused by the stevedores, the</div></div>
        <div class="r"><div class="n">866</div><div class="t">Charterers shall be liable for</div></div>
        <div class="r"><div class="n">867</div><div class="t">(A) any and all damage to the Vessel, and;</div></div>
        <div class="r"><div class="n">868</div><div class="t">(B) any replacement cost for the Vessel’s lost or</div></div>
        <div class="r"><div class="n">869</div><div class="t">damaged lashing and securing equipment,</div></div>
        <div class="r"><div class="n">870</div><div class="t">provided the Master has notified the Charterers</div></div>
        <div class="r"><div class="n">871</div><div class="t">or their agents, in writing, within 24 hours of the</div></div>
        <div class="r"><div class="n">872</div><div class="t">occurrence or as soon as possible thereafter but</div></div>
        <div class="r"><div class="n">873</div><div class="t">latest when the damage could have been</div></div>
        <div class="r"><div class="n">874</div><div class="t">discovered by the exercise of due diligence. The</div></div>
        <div class="r"><div class="n">875</div><div class="t">Master shall use his best efforts to obtain written</div></div>
        <div class="r"><div class="n">876</div><div class="t">acknowledgement by the party or parties causing</div></div>
        <div class="r"><div class="n">877</div><div class="t">damage unless the damage has been made good</div></div>
        <div class="r"><div class="n">878</div><div class="t">in the meantime. The Charterers shall pay for</div></div>
        <div class="r"><div class="n">879</div><div class="t">stevedore damage whether or not payment has</div></div>
        <div class="r"><div class="n">880</div><div class="t">been made by stevedores to the Charterers.</div></div>
        <div class="r"><div class="n">881</div><div class="t">If a lumpsum has been agreed and stated in Box</div></div>
        <div class="r"><div class="n">882</div><div class="t">29 in respect of any replacement cost for the</div></div>
        <div class="r"><div class="n">883</div><div class="t">Vessel’s lost or damaged lashing or securing</div></div>
        <div class="r"><div class="n">884</div><div class="t">equipment, the Owners are not required to notify</div></div>
        <div class="r"><div class="n">885</div><div class="t">the Charterers for such lost or damaged lashing</div></div>
        <div class="r"><div class="n">886</div><div class="t">or securing equipment.</div></div>
        <div class="r"><div class="n">887</div><div class="t">(ii) Damage for which the Charterers are responsible</div></div>
        <div class="r"><div class="n">888</div><div class="t">affecting the Vessel’s seaworthiness and/or the</div></div>
        <div class="r"><div class="n">889</div><div class="t">safety of the crew and other persons on board</div></div>
        <div class="r"><div class="n">890</div><div class="t">and/or the proper working of the Vessel and/or</div></div>
        <div class="r"><div class="n">891</div><div class="t">her equipment, shall be repaired by the Owners</div></div>
        <div class="r"><div class="n">892</div><div class="t">without delay after each occurrence in the</div></div>
        <div class="r"><div class="n">893</div><div class="t">Charterers’ time and shall be paid for by the</div></div>
        <div class="r"><div class="n">894</div><div class="t">Charterers upon receipt of the Owners’ invoice.</div></div>
        <div class="r"><div class="n">895</div><div class="t">(iii) Damage for which the Charterers are responsible</div></div>
        <div class="r"><div class="n">896</div><div class="t">neither affecting the Vessel’s seaworthiness, nor</div></div>
        <div class="r"><div class="n">897</div><div class="t">the safety of the crew or other persons on board,</div></div>
        <div class="r"><div class="n">898</div><div class="t">nor the proper working of the Vessel, nor her</div></div>
        <div class="r"><div class="n">899</div><div class="t">equipment, shall be repaired by the Owners,</div></div>
        <div class="r"><div class="n">900</div><div class="t">before or after redelivery, at the Charterers’ option,</div></div>
        <div class="r"><div class="n">901</div><div class="t">concurrently with Owners’ work. No hire will be</div></div>
        <div class="r"><div class="n">902</div><div class="t">paid to the Owners except in so far as the time</div></div>
        <div class="r"><div class="n">903</div><div class="t">required for the repairs for which the Charterers</div></div>
        <div class="r"><div class="n">904</div><div class="t">are liable exceeds the time necessary to carry</div></div>
        <div class="r"><div class="n">905</div><div class="t">out the Owners’ work.</div></div>
        <div class="r"><div class="n">906</div><div class="t"><span class="b">(i) BIMCO ISPS Clause for Time Charter Parties:</span></div></div>
        <div class="r"><div class="n">907</div><div class="t">(i) (A) In accordance with the International Code for</div></div>
        <div class="r"><div class="n">908</div><div class="t">the Security of Ships and of Port Facilities and</div></div>
        <div class="r"><div class="n">909</div><div class="t">the relevant amendments to Chapter XI of SOLAS</div></div>
        <div class="r"><div class="n">910</div><div class="t">(ISPS Code) in relation to the Vessel, the Owners</div></div>
        <div class="r"><div class="n">911</div><div class="t">shall procure that both the Vessel and “the</div></div>
        <div class="r"><div class="n">912</div><div class="t">Company” (as defined by the ISPS Code) shall</div></div>
        <div class="r"><div class="n">913</div><div class="t">comply with the requirements of the ISPS Code</div></div>
        <div class="r"><div class="n">914</div><div class="t">relating to the Vessel and “the Company”. Upon</div></div>
        <div class="r"><div class="n">915</div><div class="t">request the Owners shall provide a copy of the</div></div>
        <div class="r"><div class="n">916</div><div class="t">relevant International Ship Security Certificate (or</div></div>
        <div class="r"><div class="n">917</div><div class="t">the Interim International Ship Security Certificate)</div></div>
        <div class="r"><div class="n">918</div><div class="t">to the Charterers. The Owners shall provide the</div></div>
        <div class="r"><div class="n">919</div><div class="t">Charterers with the full style contact details of the</div></div>
        <div class="r"><div class="n">920</div><div class="t">Company Security Officer (CSO).</div></div>
        <div class="r"><div class="n">921</div><div class="t">(B) Except as otherwise provided in this Charter</div></div>
        <div class="r"><div class="n">922</div><div class="t">Party, loss, damage, expense or delay, excluding</div></div>
        <div class="r"><div class="n">923</div><div class="t">consequential loss, caused by failure on the part</div></div>
        <div class="r"><div class="n">924</div><div class="t">of the Owners or “the Company” to comply with</div></div>
        <div class="r"><div class="n">925</div><div class="t">the requirements of the ISPS Code or this Clause</div></div>
        <div class="r"><div class="n">926</div><div class="t">shall be for the Owners’ account.</div></div>
        <div class="r"><div class="n">927</div><div class="t">(ii) (A) The Charterers shall provide the CSO and the</div></div>
        <div class="r"><div class="n">928</div><div class="t">Ship Security Officer (SSO)/Master with their full</div></div>
        <div class="r"><div class="n">929</div><div class="t">style contact details and, where sub-letting is</div></div>
        <div class="r"><div class="n">930</div><div class="t">permitted under the terms of this Charter Party,</div></div>
        <div class="r"><div class="n">931</div><div class="t">shall ensure that the contact details of all sub-</div></div>
        <div class="r"><div class="n">932</div><div class="t">charterers are likewise provided to the CSO and</div></div>
        <div class="r"><div class="n">933</div><div class="t">the SSO/Master. Furthermore, the Charterers</div></div>
        <div class="r"><div class="n">934</div><div class="t">shall ensure that all sub-charter parties they enter</div></div>
        <div class="r"><div class="n">935</div><div class="t">into during the period of this Charter Party contain</div></div>
        <div class="r"><div class="n">936</div><div class="t">the following provision:</div></div>
        <div class="r"><div class="n">937</div><div class="t">“The Charterers shall provide the Owners with their</div></div>
        <div class="r"><div class="n">938</div><div class="t">full style contact details and, where sub-letting is</div></div>
        <div class="r"><div class="n">939</div><div class="t">permitted under the terms of the charter party, shall</div></div>
        <div class="r"><div class="n">940</div><div class="t">ensure that the contact details of all sub-charterers</div></div>
        <div class="r"><div class="n">941</div><div class="t">are likewise provided to the Owners”.</div></div>
        <div class="r"><div class="n">942</div><div class="t">(B) Except as otherwise provided in this Charter</div></div>
        <div class="r"><div class="n">943</div><div class="t">Party, loss, damage, expense or delay, excluding</div></div>
        <div class="r"><div class="n">944</div><div class="t">consequential loss, caused by failure on the part</div></div>
        <div class="r"><div class="n">945</div><div class="t">of the Charterers to comply with this Clause shall</div></div>
        <div class="r"><div class="n">946</div><div class="t">be for the Charterers’ account.</div></div>
        <div class="r"><div class="n">947</div><div class="t">(iii) Notwithstanding anything else contained in this</div></div>
        <div class="r"><div class="n">948</div><div class="t">Charter Party all delay, costs or expenses whatso-</div></div>
        <div class="r"><div class="n">949</div><div class="t">ever arising out of or related to security regula-</div></div>
        <div class="r"><div class="n">950</div><div class="t">tions or measures required by the port facility or</div></div>
        <div class="r"><div class="n">951</div><div class="t">any relevant authority in accordance with the ISPS</div></div>
        <div class="r"><div class="n">952</div><div class="t">Code including, but not limited to, security guards,</div></div>
        <div class="r"><div class="n">953</div><div class="t">launch services, tug escorts, port security fees or</div></div>
        <div class="r"><div class="n">954</div><div class="t">taxes and inspections, shall be for the Charterers’</div></div>
        <div class="r"><div class="n">955</div><div class="t">account, unless such costs or expenses result</div></div>
        <div class="r"><div class="n">956</div><div class="t">solely from the Owners’ negligence. All measures</div></div>
        <div class="r"><div class="n">957</div><div class="t">required by the Owners to comply with the Ship</div></div>
        <div class="r"><div class="n">958</div><div class="t">Security Plan shall be for the Owners’ account.</div></div>
        <div class="r"><div class="n">959</div><div class="t">(iv) If either party makes any payment which is</div></div>
        <div class="r"><div class="n">960</div><div class="t">for the other party’s account according to this Clause,</div></div>
        <div class="r"><div class="n">961</div><div class="t">the other party shall indemnify the paying party.</div></div>
        <div class="r"><div class="n">962</div><div class="t h">17. Bills of Lading, Waybills and Other Contracts of</div></div>
        <div class="r"><div class="n">963</div><div class="t h">Carriage</div></div>
        <div class="r"><div class="n">964</div><div class="t"><span class="b">(a) Signing Contracts of Carriage:</span></div></div>
        <div class="r"><div class="n">965</div><div class="t">(i) The Charterers and/or their agents are hereby</div></div>
        <div class="r"><div class="n">966</div><div class="t">authorised by the Owners to sign bills of lading,</div></div>
        <div class="r"><div class="n">967</div><div class="t">waybills, through bills of lading, or multimodal bills</div></div>
        <div class="r"><div class="n">968</div><div class="t">of lading (hereinafter collectively referred to as</div></div>
        <div class="r"><div class="n">969</div><div class="t">Contracts of Carriage) on the Owners’ and/or</div></div>
        <div class="r"><div class="n">970</div><div class="t">Master’s behalf without prejudice to the terms and</div></div>
        <div class="r"><div class="n">971</div><div class="t">conditions of this Charter Party. However, if</div></div>
        <div class="r"><div class="n">972</div><div class="t">requested by the Charterers in writing, the Master</div></div>
        <div class="r"><div class="n">973</div><div class="t">shall sign Contracts of Carriage as presented.</div></div>
        <div class="r"><div class="n">974</div><div class="t">The Charterers shall indemnify the Owners and</div></div>
        <div class="r"><div class="n">975</div><div class="t">the Master against all consequences and liabilities</div></div>
        <div class="r"><div class="n">976</div><div class="t">arising therefrom.</div></div>
        <div class="r"><div class="n">977</div><div class="t">(ii) In the event the Master, Charterers and/or their</div></div>
        <div class="r"><div class="n">978</div><div class="t">agents, pursuant to the provisions of Clause</div></div>
    </div>
</div>

<!-- ================= PAGE 10: LINES 979-1100 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">979</div><div class="t">17(a)(i) above, sign Contracts of Carriage which</div></div>
        <div class="r"><div class="n">980</div><div class="t">extend the Owners’ responsibility beyond the</div></div>
        <div class="r"><div class="n">981</div><div class="t">period during which the cargo is on board the</div></div>
        <div class="r"><div class="n">982</div><div class="t">Vessel the Charterers shall indemnify the Owners</div></div>
        <div class="r"><div class="n">983</div><div class="t">against any claims for loss, damage or expense</div></div>
        <div class="r"><div class="n">984</div><div class="t">which may result therefrom.</div></div>
        <div class="r"><div class="n">985</div><div class="t">(iii) Neither the Charterers nor their agents shall permit</div></div>
        <div class="r"><div class="n">986</div><div class="t">the issue of any Contracts of Carriage (whether or</div></div>
        <div class="r"><div class="n">987</div><div class="t">not signed on behalf of the Owners or on behalf of</div></div>
        <div class="r"><div class="n">988</div><div class="t">the Charterers or on behalf of any Sub-charterers)</div></div>
        <div class="r"><div class="n">989</div><div class="t">incorporating, where not compulsorily applicable,</div></div>
        <div class="r"><div class="n">990</div><div class="t">the Hamburg Rules or any other legislation giving</div></div>
        <div class="r"><div class="n">991</div><div class="t">effect to the Hamburg Rules or any other legislation</div></div>
        <div class="r"><div class="n">992</div><div class="t">imposing liabilities in excess of Hague or Hague-</div></div>
        <div class="r"><div class="n">993</div><div class="t">Visby Rules.</div></div>
        <div class="r"><div class="n">994</div><div class="t">(iv) The Charterers warrant that Contracts of Carriage</div></div>
        <div class="r"><div class="n">995</div><div class="t">issued in respect of the carriage of containers and</div></div>
        <div class="r"><div class="n">996</div><div class="t">goods under this Charter Party shall contain the</div></div>
        <div class="r"><div class="n">997</div><div class="t">following clauses:</div></div>
        <div class="r"><div class="n">998</div><div class="t">(1) A “Clause Paramount” applying the Hague or</div></div>
        <div class="r"><div class="n">999</div><div class="t">Hague-Visby Rules or a carriage of goods by sea</div></div>
        <div class="r"><div class="n">1000</div><div class="t">statute making either of these mandatorily</div></div>
        <div class="r"><div class="n">1001</div><div class="t">applicable, in either case according to the practice</div></div>
        <div class="r"><div class="n">1002</div><div class="t">prevalent at the port(s) of loading.</div></div>
        <div class="r"><div class="n">1003</div><div class="t">(2) A “New Jason” clause.</div></div>
        <div class="r"><div class="n">1004</div><div class="t">(3) A “General Average” clause providing for</div></div>
        <div class="r"><div class="n">1005</div><div class="t">adjustment at a port or place at the option of the</div></div>
        <div class="r"><div class="n">1006</div><div class="t">Carrier, as defined in the Contracts of Carriage,</div></div>
        <div class="r"><div class="n">1007</div><div class="t">according to the York-Antwerp Rules 1994.</div></div>
        <div class="r"><div class="n">1008</div><div class="t">(4) A “Himalaya” or “Circular Indemnity” clause</div></div>
        <div class="r"><div class="n">1009</div><div class="t">giving the Owners the benefit of the bill of lading</div></div>
        <div class="r"><div class="n">1010</div><div class="t">terms and conditions and/or protection from</div></div>
        <div class="r"><div class="n">1011</div><div class="t">tortious claims by third parties.</div></div>
        <div class="r"><div class="n">1012</div><div class="t">(5) A “Both-to-Blame Collision” clause.</div></div>
        <div class="r"><div class="n">1013</div><div class="t"><span class="b">(b) Payment and Indemnity:</span> The Charterers shall pay</div></div>
        <div class="r"><div class="n">1014</div><div class="t">for and/or indemnify the Owners against any loss,</div></div>
        <div class="r"><div class="n">1015</div><div class="t">damage or expense which results from any breach of</div></div>
        <div class="r"><div class="n">1016</div><div class="t">the provisions of this Clause 17.</div></div>
        <div class="r"><div class="n">1017</div><div class="t h">18. Charterers’ Responsibilities/Liabilities</div></div>
        <div class="r"><div class="n">1018</div><div class="t"><span class="b">(a) Claims:</span> Except as provided in Clause 19, and</div></div>
        <div class="r"><div class="n">1019</div><div class="t">without prejudice to the Charterers’ right to initiate</div></div>
        <div class="r"><div class="n">1020</div><div class="t">recovery against the Owners under Clause 19, the</div></div>
        <div class="r"><div class="n">1021</div><div class="t">Charterers shall be responsible for all third party claims</div></div>
        <div class="r"><div class="n">1022</div><div class="t">in respect of any liability or expense whatsoever and</div></div>
        <div class="r"><div class="n">1023</div><div class="t">howsoever arising in connection with the containers and/</div></div>
        <div class="r"><div class="n">1024</div><div class="t">or goods carried pursuant to this Charter Party or to</div></div>
        <div class="r"><div class="n">1025</div><div class="t">any contract of carriage issued pursuant hereto.</div></div>
        <div class="r"><div class="n">1026</div><div class="t"><span class="b">(b) Claims Handling:</span> The Charterers shall handle,</div></div>
        <div class="r"><div class="n">1027</div><div class="t">defend and/or settle at their own expense all third party</div></div>
        <div class="r"><div class="n">1028</div><div class="t">claims in respect of any liability or expense whatsoever</div></div>
        <div class="r"><div class="n">1029</div><div class="t">and howsoever arising in connection with containers</div></div>
        <div class="r"><div class="n">1030</div><div class="t">and/or goods carried pursuant to this Charter Party, save</div></div>
        <div class="r"><div class="n">1031</div><div class="t">for limitation proceedings. (See Clause 19(f))</div></div>
        <div class="r"><div class="n">1032</div><div class="t">If any such claims as mentioned under Clause 18(a)</div></div>
        <div class="r"><div class="n">1033</div><div class="t">shall nevertheless be made against the Owners or</div></div>
        <div class="r"><div class="n">1034</div><div class="t">against any vessel owned by the Owners, the Charterers</div></div>
        <div class="r"><div class="n">1035</div><div class="t">will, at the Owners’ option, either:</div></div>
        <div class="r"><div class="n">1036</div><div class="t">(i) take over the handling and defence of such claims</div></div>
        <div class="r"><div class="n">1037</div><div class="t">and settle same at their own expense obtaining,</div></div>
        <div class="r"><div class="n">1038</div><div class="t">where appropriate, releases in joint names or,</div></div>
        <div class="r"><div class="n">1039</div><div class="t">(ii) put the Owners in funds to meet legal fees,</div></div>
        <div class="r"><div class="n">1040</div><div class="t">witness and third party expenses, excluding the</div></div>
        <div class="r"><div class="n">1041</div><div class="t">Owners’ own office expenses, any court judgment</div></div>
        <div class="r"><div class="n">1042</div><div class="t">or arbitration award, and settlement payments,</div></div>
        <div class="r"><div class="n">1043</div><div class="t">the Owners obtaining where appropriate releases</div></div>
        <div class="r"><div class="n">1044</div><div class="t">in joint names,</div></div>
        <div class="r"><div class="n">1045</div><div class="t">without prejudice to the Charterers’ right to initiate</div></div>
        <div class="r"><div class="n">1046</div><div class="t">recovery under the provisions of this Charter Party.</div></div>
        <div class="r"><div class="n">1047</div><div class="t"><span class="b">(c) General Indemnity:</span> The Charterers shall indemnify</div></div>
        <div class="r"><div class="n">1048</div><div class="t">the Owners against any expenses, fines, liabilities,</div></div>
        <div class="r"><div class="n">1049</div><div class="t">losses, damages, claims or demands which the Owners</div></div>
        <div class="r"><div class="n">1050</div><div class="t">may incur or suffer by reason of any failure of the</div></div>
        <div class="r"><div class="n">1051</div><div class="t">containers or goods or the documentation relating thereto</div></div>
        <div class="r"><div class="n">1052</div><div class="t">to comply with any relevant laws, regulations, directions</div></div>
        <div class="r"><div class="n">1053</div><div class="t">or notices of customs, port and any other authorities, or</div></div>
        <div class="r"><div class="n">1054</div><div class="t">by reasons of any infestation, contamination or</div></div>
        <div class="r"><div class="n">1055</div><div class="t">condemnation of containers or goods or infestation,</div></div>
        <div class="r"><div class="n">1056</div><div class="t">damage or contamination of the Vessel by the Charterers’</div></div>
        <div class="r"><div class="n">1057</div><div class="t">containers or goods or otherwise by reason of the</div></div>
        <div class="r"><div class="n">1058</div><div class="t">Charterers’ breach of any provisions of this Charter Party.</div></div>
        <div class="r"><div class="n">1059</div><div class="t">The Charterers shall also indemnify the Owners for all</div></div>
        <div class="r"><div class="n">1060</div><div class="t">loss, costs and expenses suffered by the Owners in</div></div>
        <div class="r"><div class="n">1061</div><div class="t">procuring the release of the Vessel where the Vessel is</div></div>
        <div class="r"><div class="n">1062</div><div class="t">arrested by virtue of an act or omission of the Charterers,</div></div>
        <div class="r"><div class="n">1063</div><div class="t">their servants or agents.</div></div>
        <div class="r"><div class="n">1064</div><div class="t"><span class="b">(d) Agency:</span> The Owners authorise and empower the</div></div>
        <div class="r"><div class="n">1065</div><div class="t">Charterers to act as the Owners’ agents to ensure that,</div></div>
        <div class="r"><div class="n">1066</div><div class="t">as against third parties, the Owners will have the benefit</div></div>
        <div class="r"><div class="n">1067</div><div class="t">of any immunities, exemptions or liberties regarding the</div></div>
        <div class="r"><div class="n">1068</div><div class="t">cargo or its carriage. Subject to the provisions of Clause</div></div>
        <div class="r"><div class="n">1069</div><div class="t">17 the Charterers shall have no authority to make</div></div>
        <div class="r"><div class="n">1070</div><div class="t">contracts imposing any obligations whatsoever upon</div></div>
        <div class="r"><div class="n">1071</div><div class="t">the Owners in respect of the cargo or its carriage.</div></div>
        <div class="r"><div class="n">1072</div><div class="t"><span class="b">(e) General Average Exclusion:</span> Nothing in this Clause</div></div>
        <div class="r"><div class="n">1073</div><div class="t">18 shall apply to preclude any claim made by the owners</div></div>
        <div class="r"><div class="n">1074</div><div class="t">of any property on board the Vessel for general average</div></div>
        <div class="r"><div class="n">1075</div><div class="t">contribution in accordance with the York-Antwerp Rules</div></div>
        <div class="r"><div class="n">1076</div><div class="t">1994.</div></div>
        <div class="r"><div class="n">1077</div><div class="t"><span class="b">(f) Claims Authority:</span> The Charterers shall make no</div></div>
        <div class="r"><div class="n">1078</div><div class="t">payment in excess of the amount stated in Box 28 in</div></div>
        <div class="r"><div class="n">1079</div><div class="t">settlement of a claim for which they intend to seek</div></div>
        <div class="r"><div class="n">1080</div><div class="t">recovery from the Owners without prior consultation with</div></div>
        <div class="r"><div class="n">1081</div><div class="t">the Owners.</div></div>
        <div class="r"><div class="n">1082</div><div class="t">The Owners authorise the Charterers to grant extensions</div></div>
        <div class="r"><div class="n">1083</div><div class="t">of time in respect of such claims provided the Charterers</div></div>
        <div class="r"><div class="n">1084</div><div class="t">give the Owners immediate notice thereof.</div></div>
        <div class="r"><div class="n">1085</div><div class="t"><span class="b">(g) Personal Injury:</span> The Charterers shall indemnify</div></div>
        <div class="r"><div class="n">1086</div><div class="t">the Owners against any claims incurred by the Owners</div></div>
        <div class="r"><div class="n">1087</div><div class="t">with respect to death or personal injury of crew</div></div>
        <div class="r"><div class="n">1088</div><div class="t">members whilst carrying out repair works in accor-</div></div>
        <div class="r"><div class="n">1089</div><div class="t">dance with Clause 20. The Charterers shall further</div></div>
        <div class="r"><div class="n">1090</div><div class="t">indemnify the Owners against any claims for death or</div></div>
        <div class="r"><div class="n">1091</div><div class="t">personal injury made by the Charterers’ servants,</div></div>
        <div class="r"><div class="n">1092</div><div class="t">agents or sub-contractors, unless and to the extent</div></div>
        <div class="r"><div class="n">1093</div><div class="t">that such claims are caused or contributed to by the</div></div>
        <div class="r"><div class="n">1094</div><div class="t">negligence of the crew.</div></div>
        <div class="r"><div class="n">1095</div><div class="t h">19. Owners’ Responsibilities/Liabilities</div></div>
        <div class="r"><div class="n">1096</div><div class="t"><span class="b">(a) Containers and Goods:</span> The Owners shall be liable</div></div>
        <div class="r"><div class="n">1097</div><div class="t">for loss, damage or expense in respect of containers</div></div>
        <div class="r"><div class="n">1098</div><div class="t">and goods arising or resulting from:</div></div>
        <div class="r"><div class="n">1099</div><div class="t">(i) their failure to exercise due diligence before and</div></div>
        <div class="r"><div class="n">1100</div><div class="t">at the commencement of the voyage to make the Vessel</div></div>
    </div>
</div>

<!-- ================= PAGE 11: LINES 1101-1224 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">1101</div><div class="t">seaworthy and to properly man, equip and</div></div>
        <div class="r"><div class="n">1102</div><div class="t">supply her and make all parts of the Vessel in</div></div>
        <div class="r"><div class="n">1103</div><div class="t">which containers and goods are carried fit and</div></div>
        <div class="r"><div class="n">1104</div><div class="t">safe for their reception, carriage and preservation,</div></div>
        <div class="r"><div class="n">1105</div><div class="t">unless the Charterers order containers or goods</div></div>
        <div class="r"><div class="n">1106</div><div class="t">to be loaded in parts of the Vessel which the</div></div>
        <div class="r"><div class="n">1107</div><div class="t">Master considers to be unfit, in which case the</div></div>
        <div class="r"><div class="n">1108</div><div class="t">Charterers shall indemnify the Owners and hold</div></div>
        <div class="r"><div class="n">1109</div><div class="t">them harmless;</div></div>
        <div class="r"><div class="n">1110</div><div class="t">(ii) their failure to exercise due diligence to properly</div></div>
        <div class="r"><div class="n">1111</div><div class="t">and carefully carry, keep and care for the</div></div>
        <div class="r"><div class="n">1112</div><div class="t">containers and goods while on board the Vessel;</div></div>
        <div class="r"><div class="n">1113</div><div class="t">(iii) unreasonable deviation from the voyage ordered</div></div>
        <div class="r"><div class="n">1114</div><div class="t">or approved by the Charterers;</div></div>
        <div class="r"><div class="n">1115</div><div class="t">(iv) defective lashing equipment supplied by the</div></div>
        <div class="r"><div class="n">1116</div><div class="t">Owners or improper lashing pattern design;</div></div>
        <div class="r"><div class="n">1117</div><div class="t">(v) their failure to exercise due diligence to ensure</div></div>
        <div class="r"><div class="n">1118</div><div class="t">that at the commencement of the voyage the</div></div>
        <div class="r"><div class="n">1119</div><div class="t">lashings are executed correctly and serviced</div></div>
        <div class="r"><div class="n">1120</div><div class="t">during the voyage;</div></div>
        <div class="r"><div class="n">1121</div><div class="t">(vi) their failure to exercise due diligence to maintain</div></div>
        <div class="r"><div class="n">1122</div><div class="t">in good working order the lashings and securing</div></div>
        <div class="r"><div class="n">1123</div><div class="t">equipment.</div></div>
        <div class="r"><div class="n">1124</div><div class="t"><span class="b">(b) Charterers’ Cargo:</span> If the cargo is the property of</div></div>
        <div class="r"><div class="n">1125</div><div class="t">the Charterers, the Owners shall have the same</div></div>
        <div class="r"><div class="n">1126</div><div class="t">responsibilities and benefits as they would have had</div></div>
        <div class="r"><div class="n">1127</div><div class="t">under this Clause had the cargo been the property of a</div></div>
        <div class="r"><div class="n">1128</div><div class="t">third party and carried under a bill of lading incorporating</div></div>
        <div class="r"><div class="n">1129</div><div class="t">the Hague-Visby Rules.</div></div>
        <div class="r"><div class="n">1130</div><div class="t"><span class="b">(c) Personal Injury:</span> Except as provided for in Clause</div></div>
        <div class="r"><div class="n">1131</div><div class="t">18(g) and unless caused or contributed to by the</div></div>
        <div class="r"><div class="n">1132</div><div class="t">negligence of the Charterers, their servants, agents or</div></div>
        <div class="r"><div class="n">1133</div><div class="t">sub-contractors or any defect in the Charterers’</div></div>
        <div class="r"><div class="n">1134</div><div class="t">containers and/or goods and/or gear and/or equipment,</div></div>
        <div class="r"><div class="n">1135</div><div class="t">the Owners shall indemnify the Charterers against any</div></div>
        <div class="r"><div class="n">1136</div><div class="t">claims for death or personal injury having a direct</div></div>
        <div class="r"><div class="n">1137</div><div class="t">connection with the operation of the Vessel.</div></div>
        <div class="r"><div class="n">1138</div><div class="t"><span class="b">(d) Limitation of Liability:</span> Subject always to the</div></div>
        <div class="r"><div class="n">1139</div><div class="t">Owners’ right to limit liability under the applicable</div></div>
        <div class="r"><div class="n">1140</div><div class="t">limitation convention, the liability of the Owners to the</div></div>
        <div class="r"><div class="n">1141</div><div class="t">Charterers for loss, damage or expense in respect of</div></div>
        <div class="r"><div class="n">1142</div><div class="t">goods and containers as herein provided shall be limited</div></div>
        <div class="r"><div class="n">1143</div><div class="t">as follows:</div></div>
        <div class="r"><div class="n">1144</div><div class="t">(i) In respect of goods liability shall be limited to</div></div>
        <div class="r"><div class="n">1145</div><div class="t">SDR666.67 per package or unit or SDR2.00 per</div></div>
        <div class="r"><div class="n">1146</div><div class="t">kilo of gross weight of the goods lost or damaged,</div></div>
        <div class="r"><div class="n">1147</div><div class="t">whichever is the higher.</div></div>
        <div class="r"><div class="n">1148</div><div class="t">(ii) In respect of containers, liability shall be the</div></div>
        <div class="r"><div class="n">1149</div><div class="t">reasonable cost of repair or the value of the container</div></div>
        <div class="r"><div class="n">1150</div><div class="t">at the time of such loss or damage,</div></div>
        <div class="r"><div class="n">1151</div><div class="t">whichever is the lesser. The value of a leased</div></div>
        <div class="r"><div class="n">1152</div><div class="t">container is the value stated in the lease</div></div>
        <div class="r"><div class="n">1153</div><div class="t">agreement and for an owned container it is its</div></div>
        <div class="r"><div class="n">1154</div><div class="t">market value. For the purpose of this Charter Party</div></div>
        <div class="r"><div class="n">1155</div><div class="t">containers not owned or leased by the Charterers</div></div>
        <div class="r"><div class="n">1156</div><div class="t">shall be regarded as goods for liability purposes.</div></div>
        <div class="r"><div class="n">1157</div><div class="t"><span class="b">(e) Cargo Claim and Time Bar:</span> Definition - For the</div></div>
        <div class="r"><div class="n">1158</div><div class="t">purpose of this Clause 19(e), “Cargo Claim” means a</div></div>
        <div class="r"><div class="n">1159</div><div class="t">claim for loss, damage, shortage (including slackage,</div></div>
        <div class="r"><div class="n">1160</div><div class="t">ullage or pilferage), overcarriage of or delay to cargo</div></div>
        <div class="r"><div class="n">1161</div><div class="t">including customs fines or fines in respect of such loss,</div></div>
        <div class="r"><div class="n">1162</div><div class="t">damage, shortage, overcarriage or delay and includes:</div></div>
        <div class="r"><div class="n">1163</div><div class="t">(i) any legal costs or interest claimed by the original</div></div>
        <div class="r"><div class="n">1164</div><div class="t">claimant making such a claim;</div></div>
        <div class="r"><div class="n">1165</div><div class="t">(ii) all legal, Club correspondents’ and experts’ costs</div></div>
        <div class="r"><div class="n">1166</div><div class="t">reasonably incurred in the defence of or in the</div></div>
        <div class="r"><div class="n">1167</div><div class="t">settlement of the claim made by the original</div></div>
        <div class="r"><div class="n">1168</div><div class="t">claimant, but shall not include any costs of</div></div>
        <div class="r"><div class="n">1169</div><div class="t">whatsoever nature incurred in making a claim or</div></div>
        <div class="r"><div class="n">1170</div><div class="t">in seeking an indemnity under this Charter Party.</div></div>
        <div class="r"><div class="n">1171</div><div class="t">In respect of any Cargo Claims as between the Owners</div></div>
        <div class="r"><div class="n">1172</div><div class="t">and the Charterers, brought under this sub-clause 19(e),</div></div>
        <div class="r"><div class="n">1173</div><div class="t">unless extensions of time have been sought or obtained</div></div>
        <div class="r"><div class="n">1174</div><div class="t">from one party by the other or notice of arbitration has</div></div>
        <div class="r"><div class="n">1175</div><div class="t">been given by either party, such claim(s) shall be</div></div>
        <div class="r"><div class="n">1176</div><div class="t">deemed to be waived and absolutely time barred upon</div></div>
        <div class="r"><div class="n">1177</div><div class="t">the expiry of two years reckoned from the date when</div></div>
        <div class="r"><div class="n">1178</div><div class="t">the cargo was or should have been delivered. When</div></div>
        <div class="r"><div class="n">1179</div><div class="t">the Hamburg Rules apply compulsorily the above time</div></div>
        <div class="r"><div class="n">1180</div><div class="t">bar shall be extended to three years.</div></div>
        <div class="r"><div class="n">1181</div><div class="t"><span class="b">(f) Limitation Proceedings:</span> The Owners shall control</div></div>
        <div class="r"><div class="n">1182</div><div class="t">and conduct any limitation proceedings on the joint</div></div>
        <div class="r"><div class="n">1183</div><div class="t">behalf of the Owners and the Charterers. If successful,</div></div>
        <div class="r"><div class="n">1184</div><div class="t">any unrecovered costs of such proceedings shall be</div></div>
        <div class="r"><div class="n">1185</div><div class="t">borne equally between the Owners and the Charterers.</div></div>
        <div class="r"><div class="n">1186</div><div class="t">If unsuccessful, the costs shall be borne by the party</div></div>
        <div class="r"><div class="n">1187</div><div class="t">responsible under the terms of this Charter Party for</div></div>
        <div class="r"><div class="n">1188</div><div class="t">the factor which caused the proceedings to fail. If more</div></div>
        <div class="r"><div class="n">1189</div><div class="t">than one factor contributed and the Owners and the</div></div>
        <div class="r"><div class="n">1190</div><div class="t">Charterers were each responsible for at least one</div></div>
        <div class="r"><div class="n">1191</div><div class="t">factor the costs shall be borne equally.</div></div>
        <div class="r"><div class="n">1192</div><div class="t h">20. Refrigerated Goods</div></div>
        <div class="r"><div class="n">1193</div><div class="t">In respect of integral refrigerated containers or any other</div></div>
        <div class="r"><div class="n">1194</div><div class="t">container with any machinery for temperature/</div></div>
        <div class="r"><div class="n">1195</div><div class="t">atmosphere control containing goods, the Owners shall</div></div>
        <div class="r"><div class="n">1196</div><div class="t">only be responsible for the provision of electrical power</div></div>
        <div class="r"><div class="n">1197</div><div class="t">(see Clause 11(e)). The Owners shall monitor and record</div></div>
        <div class="r"><div class="n">1198</div><div class="t">the performance of all such units minimum once daily</div></div>
        <div class="r"><div class="n">1199</div><div class="t">whilst on board in accordance with the Charterers’ 1200</div></div>
        <div class="r"><div class="n">1201</div><div class="t">instructions and to repair and rectify any breakdown,</div></div>
        <div class="r"><div class="n">1202</div><div class="t">fault or deficiency which may occur in respect of such</div></div>
        <div class="r"><div class="n">1203</div><div class="t">units, using the resources on board the Vessel, however</div></div>
        <div class="r"><div class="n">1204</div><div class="t">always subject to weather conditions. The Charterers</div></div>
        <div class="r"><div class="n">1205</div><div class="t">shall furnish the Master with separate written instructions</div></div>
        <div class="r"><div class="n">1206</div><div class="t">as regards the temperature setting of each reefer</div></div>
        <div class="r"><div class="n">1207</div><div class="t">container and cooling/carriage instructions to be</div></div>
        <div class="r"><div class="n">1208</div><div class="t">maintained during the voyage. The Charterers shall</div></div>
        <div class="r"><div class="n">1209</div><div class="t">arrange for reefer repair kit and manuals to be placed</div></div>
        <div class="r"><div class="n">1210</div><div class="t">on board the Vessel which shall include specialised tools</div></div>
        <div class="r"><div class="n">1211</div><div class="t">and spare parts. Such repair kits shall be replenished</div></div>
        <div class="r"><div class="n">1212</div><div class="t">by the Charterers upon the Master’s request.</div></div>
        <div class="r"><div class="n">1213</div><div class="t">If repair works are performed by the crew, all additional</div></div>
        <div class="r"><div class="n">1214</div><div class="t">expenses incurred by the Owners, including crew time</div></div>
        <div class="r"><div class="n">1215</div><div class="t">and spare parts not already supplied and paid for by</div></div>
        <div class="r"><div class="n">1216</div><div class="t">Charterers, shall be for the account of the Charterers</div></div>
        <div class="r"><div class="n">1217</div><div class="t">and during the performance of the repair work the crew</div></div>
        <div class="r"><div class="n">1218</div><div class="t">shall be considered as the Charterers’ servants. The</div></div>
        <div class="r"><div class="n">1219</div><div class="t">Charterers to pay for such works as stated in Box 30.</div></div>
        <div class="r"><div class="n">1220</div><div class="t">If, however, resources on board are still insufficient,</div></div>
        <div class="r"><div class="n">1221</div><div class="t">the Owners shall immediately notify the Charterers so</div></div>
        <div class="r"><div class="n">1222</div><div class="t">they may take action to obtain any required spares or</div></div>
        <div class="r"><div class="n">1223</div><div class="t">specialised repair facilities.</div></div>
        <div class="r"><div class="n">1224</div><div class="t">Except as provided above, the Owners shall not be liable</div></div>
    </div>
</div>

<!-- ================= PAGE 12: LINES 1225-1348 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">1225</div><div class="t">for malfunctioning of integral refrigerated containers and</div></div>
        <div class="r"><div class="n">1226</div><div class="t">power packs put on board by the Charterers.</div></div>
        <div class="r"><div class="n">1227</div><div class="t">The Owners shall be entitled to reject and require the</div></div>
        <div class="r"><div class="n">1228</div><div class="t">Charterers to discharge any container loaded at a</div></div>
        <div class="r"><div class="n">1229</div><div class="t">temperature not within the required carriage temperature</div></div>
        <div class="r"><div class="n">1230</div><div class="t">range. If, at the Charterers’ request, the Owners consent</div></div>
        <div class="r"><div class="n">1231</div><div class="t">to receive and carry such container(s), the Charterers</div></div>
        <div class="r"><div class="n">1232</div><div class="t">shall hold the Owners harmless and indemnify them</div></div>
        <div class="r"><div class="n">1233</div><div class="t">against all consequences thereof and the Bills of Lading</div></div>
        <div class="r"><div class="n">1234</div><div class="t">shall be appropriately claused. In respect of blown-air</div></div>
        <div class="r"><div class="n">1235</div><div class="t">containers, the Owners shall be responsible only to</div></div>
        <div class="r"><div class="n">1236</div><div class="t">maintain the supply of air at the required temperature to</div></div>
        <div class="r"><div class="n">1237</div><div class="t">the containers, provided properinstructions are given to</div></div>
        <div class="r"><div class="n">1238</div><div class="t">the Master by the Charterers and the containers are</div></div>
        <div class="r"><div class="n">1239</div><div class="t">presented at the carriage temperatures.</div></div>
        <div class="r"><div class="n">1240</div><div class="t h">21. Exceptions</div></div>
        <div class="r"><div class="n">1241</div><div class="t">As between the Owners and the Charterers,</div></div>
        <div class="r"><div class="n">1242</div><div class="t">responsibility for any loss, damage, delay orfailure</div></div>
        <div class="r"><div class="n">1243</div><div class="t">of performance under this Charter Party not dealt with</div></div>
        <div class="r"><div class="n">1244</div><div class="t">in Clauses 18 and 19 shall be subject to the following</div></div>
        <div class="r"><div class="n">1245</div><div class="t">mutual exceptions:</div></div>
        <div class="r"><div class="n">1246</div><div class="t">Act of God, act of war, act of terrorism, civil</div></div>
        <div class="r"><div class="n">1247</div><div class="t">commotions,strike, lockouts, restraint of princes and</div></div>
        <div class="r"><div class="n">1248</div><div class="t">rulers, and quarantine restrictions.</div></div>
        <div class="r"><div class="n">1249</div><div class="t">In addition, any responsibility of the Owners not dealt</div></div>
        <div class="r"><div class="n">1250</div><div class="t">with in Clause 19 shall be subject to the following</div></div>
        <div class="r"><div class="n">1251</div><div class="t">exceptions:</div></div>
        <div class="r"><div class="n">1252</div><div class="t">Any act, neglect or default of the Master, pilots or other</div></div>
        <div class="r"><div class="n">1253</div><div class="t">servants of the Owners in the navigation or management</div></div>
        <div class="r"><div class="n">1254</div><div class="t">of the Vessel, fire or explosion not due to the personal</div></div>
        <div class="r"><div class="n">1255</div><div class="t">fault of the Owners or their manager, collision</div></div>
        <div class="r"><div class="n">1256</div><div class="t">or stranding, unforeseeable breakdown of or any latent</div></div>
        <div class="r"><div class="n">1257</div><div class="t">defect in the Vessel’s hull, equipment or machinery.</div></div>
        <div class="r"><div class="n">1258</div><div class="t">The above provisions shall in no way affect the</div></div>
        <div class="r"><div class="n">1259</div><div class="t">provisions as to off-hire in this Charter Party.</div></div>
        <div class="r"><div class="n">1260</div><div class="t h">22. Navigation</div></div>
        <div class="r"><div class="n">1261</div><div class="t">Nothing herein stated is to be construed as a demise of</div></div>
        <div class="r"><div class="n">1262</div><div class="t">the Vessel to the Charterers. The Owners shall remain</div></div>
        <div class="r"><div class="n">1263</div><div class="t">responsible for the navigation of the Vessel, acts of pilots</div></div>
        <div class="r"><div class="n">1264</div><div class="t">and tug boats, insurance, crew, and all other matters,</div></div>
        <div class="r"><div class="n">1265</div><div class="t">same as when trading for their own account.</div></div>
        <div class="r"><div class="n">1266</div><div class="t h">23. Insurances</div></div>
        <div class="r"><div class="n">1267</div><div class="t"><span class="b">(a) Hull and Machinery:</span> The Ownersshall insure the</div></div>
        <div class="r"><div class="n">1268</div><div class="t">Vessel under Institute Time Clauses or similar clauses</div></div>
        <div class="r"><div class="n">1269</div><div class="t">for INL trading against loss, damage and collision</div></div>
        <div class="r"><div class="n">1270</div><div class="t">liabilitiesfor the insured value as stated in Box 23. Upon</div></div>
        <div class="r"><div class="n">1271</div><div class="t">10 days notice to the Charterers, the Owners shall be</div></div>
        <div class="r"><div class="n">1272</div><div class="t">entitled to effect any reasonable change to the insured</div></div>
        <div class="r"><div class="n">1273</div><div class="t">value of the Vessel. The Charterers shall take out</div></div>
        <div class="r"><div class="n">1274</div><div class="t">insurance for Charterers’ liability to hull for the insured</div></div>
        <div class="r"><div class="n">1275</div><div class="t">value of the Vessel. The Owners agree that their insured</div></div>
        <div class="r"><div class="n">1276</div><div class="t">value for the purpose of this Clause shallrepresent the</div></div>
        <div class="r"><div class="n">1277</div><div class="t">Charterers maximum liability to the Owners for damage</div></div>
        <div class="r"><div class="n">1278</div><div class="t">to the Vessel in accordance with Clause 16(h), including</div></div>
        <div class="r"><div class="n">1279</div><div class="t">time spent on repairs.</div></div>
        <div class="r"><div class="n">1280</div><div class="t"><span class="b">(b) Protection and Indemnity (P&I):</span> The Owners and</div></div>
        <div class="r"><div class="n">1281</div><div class="t">the Charterers shall ensure that the Vessel isfully</div></div>
        <div class="r"><div class="n">1282</div><div class="t">covered with their respective P&I Clubs as indicated in</div></div>
        <div class="r"><div class="n">1283</div><div class="t">Boxes 26 and 27. The Owners and the Charterers shall</div></div>
        <div class="r"><div class="n">1284</div><div class="t">not change P&I Clubs without the prior written consent</div></div>
        <div class="r"><div class="n">1285</div><div class="t">of the other party, which shall not be unreasonably</div></div>
        <div class="r"><div class="n">1286</div><div class="t">withheld.</div></div>
        <div class="r"><div class="n">1287</div><div class="t"><span class="b">(c) War Risks:</span> Notwithstanding the provisions of</div></div>
        <div class="r"><div class="n">1288</div><div class="t">Clause 25(d)(i), the Owners shall insure the Vessel</div></div>
        <div class="r"><div class="n">1289</div><div class="t">against War Risks and War P&I Risks for INL trading</div></div>
        <div class="r"><div class="n">1290</div><div class="t">areas but excluding any restricted or prohibited areas</div></div>
        <div class="r"><div class="n">1291</div><div class="t">or areas designated as a war zone and irrespective of</div></div>
        <div class="r"><div class="n">1292</div><div class="t">whether or not insurance may be available on payment</div></div>
        <div class="r"><div class="n">1293</div><div class="t">of an additional premium.</div></div>
        <div class="r"><div class="n">1294</div><div class="t"><span class="b">(d) Maintenance of Insurances:</span> The Owners and</div></div>
        <div class="r"><div class="n">1295</div><div class="t">Charterers warrant that the above insurances will be</div></div>
        <div class="r"><div class="n">1296</div><div class="t">maintained with all calls paid up to date throughout the</div></div>
        <div class="r"><div class="n">1297</div><div class="t">currency of this Charter Party.</div></div>
        <div class="r"><div class="n">1298</div><div class="t h">24. BIMCO Ice Clause for Time Charter Parties</div></div>
        <div class="r"><div class="n">1299</div><div class="t">(a) The Vessel shall not be obliged to force ice but,</div></div>
        <div class="r"><div class="n">1300</div><div class="t">subject to the Owners’ approval having due regard to</div></div>
        <div class="r"><div class="n">1301</div><div class="t">its size, construction and class, may follow ice-breakers.</div></div>
        <div class="r"><div class="n">1302</div><div class="t">(b) The Vessel shall not be required to enter or remain</div></div>
        <div class="r"><div class="n">1303</div><div class="t">in any icebound port or area, nor any port or area where</div></div>
        <div class="r"><div class="n">1304</div><div class="t">lights, lightships, markers or buoys have been or are</div></div>
        <div class="r"><div class="n">1305</div><div class="t">about to be withdrawn by reason of ice, nor where on</div></div>
        <div class="r"><div class="n">1306</div><div class="t">account of ice there is, in the Master’ssole discretion,</div></div>
        <div class="r"><div class="n">1307</div><div class="t">a risk that, in the ordinary course of events, the Vessel</div></div>
        <div class="r"><div class="n">1308</div><div class="t">will not be able safely to enter and remain at the port or</div></div>
        <div class="r"><div class="n">1309</div><div class="t">area or to depart after completion of loading or</div></div>
        <div class="r"><div class="n">1310</div><div class="t">discharging. If, on account of ice, the Master in his sole</div></div>
        <div class="r"><div class="n">1311</div><div class="t">discretion considers it unsafe to proceed to, enter or</div></div>
        <div class="r"><div class="n">1312</div><div class="t">remain at the place of loading or discharging for fear of</div></div>
        <div class="r"><div class="n">1313</div><div class="t">the Vessel being frozen in and/or damaged, he shall be</div></div>
        <div class="r"><div class="n">1314</div><div class="t">at liberty to sail to the nearest ice-free and safe place</div></div>
        <div class="r"><div class="n">1315</div><div class="t">and there await the Charterers’ instructions.</div></div>
        <div class="r"><div class="n">1316</div><div class="t">(c) Any delay or deviation caused by or resulting from</div></div>
        <div class="r"><div class="n">1317</div><div class="t">ice shall be for the Charterers’ account and the Vessel</div></div>
        <div class="r"><div class="n">1318</div><div class="t">shallremain on-hire.</div></div>
        <div class="r"><div class="n">1319</div><div class="t">(d) Any additional premiums and/or calls required by</div></div>
        <div class="r"><div class="n">1320</div><div class="t">the Vessel’s underwriters due to the Vessel entering or</div></div>
        <div class="r"><div class="n">1321</div><div class="t">remaining in any icebound port or area,shall be for the</div></div>
        <div class="r"><div class="n">1322</div><div class="t">Charterers’ account.</div></div>
        <div class="r"><div class="n">1323</div><div class="t h">25. War Risks (CONWARTIME 2004)</div></div>
        <div class="r"><div class="n">1324</div><div class="t">(a) For the purpose of this Clause, the words:</div></div>
        <div class="r"><div class="n">1325</div><div class="t">(i) “Owners” shall include the shipowners, bareboat</div></div>
        <div class="r"><div class="n">1326</div><div class="t">charterers, disponent owners, managers or other</div></div>
        <div class="r"><div class="n">1327</div><div class="t">operators who are charged with the management</div></div>
        <div class="r"><div class="n">1328</div><div class="t">of the Vessel, and the Master; and</div></div>
        <div class="r"><div class="n">1329</div><div class="t">(ii) “War Risks” shall include any actual, threatened</div></div>
        <div class="r"><div class="n">1330</div><div class="t">or reported war, act of war, civil war, hostilities,</div></div>
        <div class="r"><div class="n">1331</div><div class="t">revolution, rebellion, civil commotion, warlike</div></div>
        <div class="r"><div class="n">1332</div><div class="t">operations, laying of mines, acts of piracy, acts of</div></div>
        <div class="r"><div class="n">1333</div><div class="t">terrorists, acts of hostility or malicious damage,</div></div>
        <div class="r"><div class="n">1334</div><div class="t">blockades (whether imposed against all vessels</div></div>
        <div class="r"><div class="n">1335</div><div class="t">or imposed selectively against vessels of certain</div></div>
        <div class="r"><div class="n">1336</div><div class="t">flags or ownership, or against certain cargoes or</div></div>
        <div class="r"><div class="n">1337</div><div class="t">crews or otherwise howsoever), by any person,</div></div>
        <div class="r"><div class="n">1338</div><div class="t">body, terrorist or political group, or the Government</div></div>
        <div class="r"><div class="n">1339</div><div class="t">of any state whatsoever, which, in the reasonable</div></div>
        <div class="r"><div class="n">1340</div><div class="t">judgement of the Master and/or the Owners, may</div></div>
        <div class="r"><div class="n">1341</div><div class="t">be dangerous or are likely to be or to become</div></div>
        <div class="r"><div class="n">1342</div><div class="t">dangerous to the Vessel, her cargo, crew or other</div></div>
        <div class="r"><div class="n">1343</div><div class="t">persons on board the Vessel.</div></div>
        <div class="r"><div class="n">1344</div><div class="t">(b) The Vessel, unless the written consent of the</div></div>
        <div class="r"><div class="n">1345</div><div class="t">Owners be first obtained, shall not be ordered to</div></div>
        <div class="r"><div class="n">1346</div><div class="t">or required to continue to or through, any port, place, area</div></div>
        <div class="r"><div class="n">1347</div><div class="t">or zone (whether of land or sea), or any waterway or</div></div>
        <div class="r"><div class="n">1348</div><div class="t">canal, where it appears that the Vessel, her cargo, crew</div></div>
    </div>
</div>

<!-- ================= PAGE 13: LINES 1349-1472 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">1349</div><div class="t">or other persons on board the Vessel, in the reasonable</div></div>
        <div class="r"><div class="n">1350</div><div class="t">judgement of the Master and/or the Owners, may be,</div></div>
        <div class="r"><div class="n">1351</div><div class="t">or are likely to be, exposed to War Risks. Should the</div></div>
        <div class="r"><div class="n">1352</div><div class="t">Vessel be within any such place as aforesaid, which</div></div>
        <div class="r"><div class="n">1353</div><div class="t">only becomes dangerous, or is likely to be or to become</div></div>
        <div class="r"><div class="n">1354</div><div class="t">dangerous, after her entry into it,she shall be at liberty</div></div>
        <div class="r"><div class="n">1355</div><div class="t">to leave it.</div></div>
        <div class="r"><div class="n">1356</div><div class="t"><span class="b">(c)</span> The Vessel shall not be required to load contraband</div></div>
        <div class="r"><div class="n">1357</div><div class="t">cargo, or to pass through any blockade, whether such</div></div>
        <div class="r"><div class="n">1358</div><div class="t">blockade be imposed on all vessels, or is imposed</div></div>
        <div class="r"><div class="n">1359</div><div class="t">selectively in any way whatsoever against vessels of</div></div>
        <div class="r"><div class="n">1360</div><div class="t">certain flags or ownership, or against certain cargoes</div></div>
        <div class="r"><div class="n">1361</div><div class="t">or crews or otherwise howsoever, or to proceed to an area</div></div>
        <div class="r"><div class="n">1362</div><div class="t">where she shall be subject, or is likely to be subject to a</div></div>
        <div class="r"><div class="n">1363</div><div class="t">belligerent’s right of search and/or confiscation.</div></div>
        <div class="r"><div class="n">1364</div><div class="t"><span class="b">(d)</span> (i) The Owners may effect war risks insurance in</div></div>
        <div class="r"><div class="n">1365</div><div class="t">respect of the Hull and Machinery of the Vessel</div></div>
        <div class="r"><div class="n">1366</div><div class="t">and their other interests (including, but not limited</div></div>
        <div class="r"><div class="n">1367</div><div class="t">to, loss of earnings and detention, the crew and</div></div>
        <div class="r"><div class="n">1368</div><div class="t">their Protection and Indemnity Risks), and the</div></div>
        <div class="r"><div class="n">1369</div><div class="t">premiums and/or calls therefor shall be for their</div></div>
        <div class="r"><div class="n">1370</div><div class="t">account.</div></div>
        <div class="r"><div class="n">1371</div><div class="t">(ii) If the Underwriters of such insurance should re 1371 quire payment of premiums and/or calls because,</div></div>
        <div class="r"><div class="n">1372</div><div class="t">pursuant to the Charterers’ orders, the Vessel is</div></div>
        <div class="r"><div class="n">1373</div><div class="t">within, or is due to enter and remain within, or</div></div>
        <div class="r"><div class="n">1374</div><div class="t">pass through any area or areas which are speci 1375 fied by such Underwriters as being subject to</div></div>
        <div class="r"><div class="n">1376</div><div class="t">additional premiums because of War Risks, then</div></div>
        <div class="r"><div class="n">1377</div><div class="t">the actual premiums and/or calls paid shall be</div></div>
        <div class="r"><div class="n">1378</div><div class="t">reimbursed by the Charterers to the Owners at</div></div>
        <div class="r"><div class="n">1379</div><div class="t">the same time as the next payment of hire is due,</div></div>
        <div class="r"><div class="n">1380</div><div class="t">or upon redelivery, whichever occurs first.</div></div>
        <div class="r"><div class="n">1381</div><div class="t"><span class="b">(e)</span> If the Owners become liable under the terms of</div></div>
        <div class="r"><div class="n">1382</div><div class="t">employment to pay to the crew any bonus or additional</div></div>
        <div class="r"><div class="n">1383</div><div class="t">wages in respect of sailing into an area which is</div></div>
        <div class="r"><div class="n">1384</div><div class="t">dangerous in the manner defined by the said terms,</div></div>
        <div class="r"><div class="n">1385</div><div class="t">then the actual bonus or additional wages paid shall be</div></div>
        <div class="r"><div class="n">1386</div><div class="t">reimbursed to the Owners by the Charterers at the same</div></div>
        <div class="r"><div class="n">1387</div><div class="t">time as the next payment of hire is due, or upon</div></div>
        <div class="r"><div class="n">1388</div><div class="t">redelivery, whichever occurs first.</div></div>
        <div class="r"><div class="n">1389</div><div class="t"><span class="b">(f)</span> The Vessel shall have liberty:</div></div>
        <div class="r"><div class="n">1390</div><div class="t">(i) to comply with all orders, directions, recommen 1391 dations or advice as to departure, arrival, routes,</div></div>
        <div class="r"><div class="n">1392</div><div class="t">sailing in convoy, ports of call,stoppages,</div></div>
        <div class="r"><div class="n">1393</div><div class="t">destinations, discharge of cargo, delivery, or in</div></div>
        <div class="r"><div class="n">1394</div><div class="t">any other way whatsoever, which are given by</div></div>
        <div class="r"><div class="n">1395</div><div class="t">the Government of the Nation under whose flag</div></div>
        <div class="r"><div class="n">1396</div><div class="t">the Vessel sails, or other Government to whose</div></div>
        <div class="r"><div class="n">1397</div><div class="t">laws the Owners are subject, or any other</div></div>
        <div class="r"><div class="n">1398</div><div class="t">Government, body or group whatsoever acting</div></div>
        <div class="r"><div class="n">1399</div><div class="t">with the power to compel compliance with their</div></div>
        <div class="r"><div class="n">1400</div><div class="t">orders or directions;</div></div>
        <div class="r"><div class="n">1401</div><div class="t">(ii) to comply with the order, directions or recommen 1402 dations of any war risks underwriters who have</div></div>
        <div class="r"><div class="n">1403</div><div class="t">the authority to give the same under the terms of</div></div>
        <div class="r"><div class="n">1404</div><div class="t">the war risks insurance;</div></div>
        <div class="r"><div class="n">1405</div><div class="t">(iii) to comply with the terms of any resolution of the</div></div>
        <div class="r"><div class="n">1406</div><div class="t">Security Council of the United Nations, the</div></div>
        <div class="r"><div class="n">1407</div><div class="t">effective orders of any other Supranational body</div></div>
        <div class="r"><div class="n">1408</div><div class="t">which has the right to issue and give the same,</div></div>
        <div class="r"><div class="n">1409</div><div class="t">and with national laws aimed at enforcing the</div></div>
        <div class="r"><div class="n">1410</div><div class="t">same to which the Owners are subject, and to</div></div>
        <div class="r"><div class="n">1411</div><div class="t">obey the orders and directions of those who are</div></div>
        <div class="r"><div class="n">1412</div><div class="t">charged with their enforcement;</div></div>
        <div class="r"><div class="n">1413</div><div class="t">(iv) to discharge at any other port any cargo or part</div></div>
        <div class="r"><div class="n">1414</div><div class="t">thereof which may render the Vessel liable to</div></div>
        <div class="r"><div class="n">1415</div><div class="t">confiscation as a contraband carrier;</div></div>
        <div class="r"><div class="n">1416</div><div class="t">(v) to call at any other port to change the crew or any</div></div>
        <div class="r"><div class="n">1417</div><div class="t">part thereof or other persons on board the Vessel</div></div>
        <div class="r"><div class="n">1418</div><div class="t">when there is reason to believe that they may be</div></div>
        <div class="r"><div class="n">1419</div><div class="t">subject to internment, imprisonment or other</div></div>
        <div class="r"><div class="n">1420</div><div class="t">sanctions.</div></div>
        <div class="r"><div class="n">1421</div><div class="t"><span class="b">(g)</span> If in accordance with their rights under the</div></div>
        <div class="r"><div class="n">1422</div><div class="t">foregoing provisions of this Clause, the Owners shall</div></div>
        <div class="r"><div class="n">1423</div><div class="t">refuse to proceed to the loading or discharging ports,</div></div>
        <div class="r"><div class="n">1424</div><div class="t">or any one or more of them, they shall immediately</div></div>
        <div class="r"><div class="n">1425</div><div class="t">inform the Charterers. No cargo shall be discharged at</div></div>
        <div class="r"><div class="n">1426</div><div class="t">any alternative port without first giving the Charterers</div></div>
        <div class="r"><div class="n">1427</div><div class="t">notice of the Owners’ intention to do so and requesting</div></div>
        <div class="r"><div class="n">1428</div><div class="t">them to nominate a safe port for such discharge. Failing</div></div>
        <div class="r"><div class="n">1429</div><div class="t">such nomination by the Charterers within 48 hours of</div></div>
        <div class="r"><div class="n">1430</div><div class="t">the receipt of such notice and request, the Owners may</div></div>
        <div class="r"><div class="n">1431</div><div class="t">discharge the cargo at any safe port of their own choice.</div></div>
        <div class="r"><div class="n">1432</div><div class="t"><span class="b">(h)</span> If in compliance with any of the provisions of sub 1433 clauses (b) to (g) of this Clause anything is done or not</div></div>
        <div class="r"><div class="n">1434</div><div class="t">done, such shall not be deemed a deviation, butshall</div></div>
        <div class="r"><div class="n">1435</div><div class="t">be considered as due fulfilment of this Charter Party.</div></div>
        <div class="r"><div class="n">1436</div><div class="t h">26. BIMCO Dispute Resolution Clause</div></div>
        <div class="r"><div class="n">1437</div><div class="t">*)<span class="b">(a)</span> This Charter Party shall be governed by and</div></div>
        <div class="r"><div class="n">1438</div><div class="t">construed in accordance with English law and any</div></div>
        <div class="r"><div class="n">1439</div><div class="t">dispute arising out of or in connection with this Charter</div></div>
        <div class="r"><div class="n">1440</div><div class="t">Party shall be referred to arbitration in London in</div></div>
        <div class="r"><div class="n">1441</div><div class="t">accordance with the Arbitration Act 1996 or any statutory</div></div>
        <div class="r"><div class="n">1442</div><div class="t">modification orre-enactment thereof save to the extent</div></div>
        <div class="r"><div class="n">1443</div><div class="t">necessary to give effect to the provisions of this Clause.</div></div>
        <div class="r"><div class="n">1444</div><div class="t">The arbitration shall be conducted in accordance with</div></div>
        <div class="r"><div class="n">1445</div><div class="t">the London Maritime Arbitrators Association (LMAA)</div></div>
        <div class="r"><div class="n">1446</div><div class="t">Terms current at the time when the arbitration</div></div>
        <div class="r"><div class="n">1447</div><div class="t">proceedings are commenced.</div></div>
        <div class="r"><div class="n">1448</div><div class="t">The reference shall be to three arbitrators. A party wishing</div></div>
        <div class="r"><div class="n">1449</div><div class="t">to refer a dispute to arbitration shall appoint its arbitrator</div></div>
        <div class="r"><div class="n">1450</div><div class="t">and send notice of such appointment in writing to the</div></div>
        <div class="r"><div class="n">1451</div><div class="t">other party requiring the other party to appoint its own</div></div>
        <div class="r"><div class="n">1452</div><div class="t">arbitrator within 14 calendar days of that notice and stating</div></div>
        <div class="r"><div class="n">1453</div><div class="t">that it will appoint its arbitrator as sole arbitrator unless</div></div>
        <div class="r"><div class="n">1454</div><div class="t">the other party appoints its own arbitrator and gives notice</div></div>
        <div class="r"><div class="n">1455</div><div class="t">that it has done so within the 14 days specified. If the</div></div>
        <div class="r"><div class="n">1456</div><div class="t">other party does not appoint its own arbitrator and give</div></div>
        <div class="r"><div class="n">1457</div><div class="t">notice that it has done so within the 14 days specified,</div></div>
        <div class="r"><div class="n">1458</div><div class="t">the party referring a dispute to arbitration may, without</div></div>
        <div class="r"><div class="n">1459</div><div class="t">the requirement of any further prior notice to the other</div></div>
        <div class="r"><div class="n">1460</div><div class="t">party, appoint its arbitrator as sole arbitrator and shall</div></div>
        <div class="r"><div class="n">1461</div><div class="t">advise the other party accordingly. The award of a sole</div></div>
        <div class="r"><div class="n">1462</div><div class="t">arbitrator shall be binding on both parties as if he had</div></div>
        <div class="r"><div class="n">1463</div><div class="t">been appointed by agreement.</div></div>
        <div class="r"><div class="n">1464</div><div class="t">Nothing herein shall prevent the parties agreeing in</div></div>
        <div class="r"><div class="n">1465</div><div class="t">writing to vary these provisions to provide for the</div></div>
        <div class="r"><div class="n">1466</div><div class="t">appointment of a sole arbitrator.</div></div>
        <div class="r"><div class="n">1467</div><div class="t">In cases where neither the claim nor any counterclaim</div></div>
        <div class="r"><div class="n">1468</div><div class="t">exceeds the sum of US$50,000 (or such other sum as</div></div>
        <div class="r"><div class="n">1469</div><div class="t">the parties may agree) the arbitration shall be conducted</div></div>
        <div class="r"><div class="n">1470</div><div class="t">in accordance with the LMAA Small Claims Procedure</div></div>
        <div class="r"><div class="n">1471</div><div class="t">current at the time when the arbitration proceedings are</div></div>
        <div class="r"><div class="n">1472</div><div class="t">commenced.</div></div>
    </div>
</div>

<!-- ================= PAGE 14: LINES 1473-1576 ================= -->
<div class="page">
    <div class="part2-title">PART II<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div class="cols-container">
        <div class="r"><div class="n">1473</div><div class="t">*)<span class="b">(b)</span> This Charter Party shall be governed by and</div></div>
        <div class="r"><div class="n">1474</div><div class="t">construed in accordance with Title 9 of the United States</div></div>
        <div class="r"><div class="n">1475</div><div class="t">Code and the Maritime Law of the United States and</div></div>
        <div class="r"><div class="n">1476</div><div class="t">any dispute arising out of or in connection with this</div></div>
        <div class="r"><div class="n">1477</div><div class="t">Charter Party shall be referred to three persons at New</div></div>
        <div class="r"><div class="n">1478</div><div class="t">York, one to be appointed by each of the parties hereto,</div></div>
        <div class="r"><div class="n">1479</div><div class="t">and the third by the two so chosen; their decision or</div></div>
        <div class="r"><div class="n">1480</div><div class="t">that of any two of them shall be final, and for the</div></div>
        <div class="r"><div class="n">1481</div><div class="t">purposes of enforcing any award, judgement may be</div></div>
        <div class="r"><div class="n">1482</div><div class="t">entered on an award by any court of competent</div></div>
        <div class="r"><div class="n">1483</div><div class="t">jurisdiction. The proceedings shall be conducted in</div></div>
        <div class="r"><div class="n">1484</div><div class="t">accordance with the rules of the Society of Maritime</div></div>
        <div class="r"><div class="n">1485</div><div class="t">Arbitrators, Inc.</div></div>
        <div class="r"><div class="n">1486</div><div class="t">In cases where neither the claim nor any counterclaim</div></div>
        <div class="r"><div class="n">1487</div><div class="t">exceeds the sum of US$50,000 (or such other sum as</div></div>
        <div class="r"><div class="n">1488</div><div class="t">the parties may agree) the arbitration shall be conducted</div></div>
        <div class="r"><div class="n">1489</div><div class="t">in accordance with the Shortened Arbitration Procedure</div></div>
        <div class="r"><div class="n">1490</div><div class="t">of the Society of Maritime Arbitrators, Inc. current at the</div></div>
        <div class="r"><div class="n">1491</div><div class="t">time when the arbitration proceedings are commenced.</div></div>
        <div class="r"><div class="n">1492</div><div class="t">*)<span class="b">(c)</span> This Charter Party shall be governed by and</div></div>
        <div class="r"><div class="n">1493</div><div class="t">construed in accordance with the laws of the place</div></div>
        <div class="r"><div class="n">1494</div><div class="t">mutually agreed by the parties and any dispute arising</div></div>
        <div class="r"><div class="n">1495</div><div class="t">out of or in connection with this Charter Party shall be</div></div>
        <div class="r"><div class="n">1496</div><div class="t">referred to arbitration at a mutually agreed place,subject</div></div>
        <div class="r"><div class="n">1497</div><div class="t">to the procedures applicable there.</div></div>
        <div class="r"><div class="n">1498</div><div class="t"><span class="b">(d)</span> Notwithstanding (a), (b) or (c) above, the parties</div></div>
        <div class="r"><div class="n">1499</div><div class="t">may agree at any time to refer to mediation any</div></div>
        <div class="r"><div class="n">1500</div><div class="t">difference and/or dispute arising out of or in connection</div></div>
        <div class="r"><div class="n">1501</div><div class="t">with this Charter Party.</div></div>
        <div class="r"><div class="n">1502</div><div class="t">In the case of a dispute in respect of which arbitration</div></div>
        <div class="r"><div class="n">1503</div><div class="t">has been commenced under(a), (b) or (c) above, the</div></div>
        <div class="r"><div class="n">1504</div><div class="t">following shall apply:</div></div>
        <div class="r"><div class="n">1505</div><div class="t">(i) Either party may at any time and from time to time</div></div>
        <div class="r"><div class="n">1506</div><div class="t">elect to refer the dispute or part of the dispute to</div></div>
        <div class="r"><div class="n">1507</div><div class="t">mediation by service on the other party of a written</div></div>
        <div class="r"><div class="n">1508</div><div class="t">notice (the “Mediation Notice”) calling on the other</div></div>
        <div class="r"><div class="n">1509</div><div class="t">party to agree to mediation.</div></div>
        <div class="r"><div class="n">1510</div><div class="t">(ii) The other party shall thereupon within 14 calendar</div></div>
        <div class="r"><div class="n">1511</div><div class="t">days of receipt of the Mediation Notice confirm that</div></div>
        <div class="r"><div class="n">1512</div><div class="t">they agree to mediation, in which case the parties</div></div>
        <div class="r"><div class="n">1513</div><div class="t">shall thereafter agree a mediator within a further</div></div>
        <div class="r"><div class="n">1514</div><div class="t">14 calendar days, failing which on the application</div></div>
        <div class="r"><div class="n">1515</div><div class="t">of either party a mediator will be appointed promptly</div></div>
        <div class="r"><div class="n">1516</div><div class="t">by the Arbitration Tribunal (“the Tribunal”) or such</div></div>
        <div class="r"><div class="n">1517</div><div class="t">person as the Tribunal may designate for that</div></div>
        <div class="r"><div class="n">1518</div><div class="t">purpose. The mediation shall be conducted in such</div></div>
        <div class="r"><div class="n">1519</div><div class="t">place and in accordance with such procedure and</div></div>
        <div class="r"><div class="n">1520</div><div class="t">on such terms as the parties may agree or, in the</div></div>
        <div class="r"><div class="n">1521</div><div class="t">event of disagreement, as may be set by the</div></div>
        <div class="r"><div class="n">1522</div><div class="t">mediator.</div></div>
        <div class="r"><div class="n">1523</div><div class="t">(iii) If the other party does not agree to mediate, that</div></div>
        <div class="r"><div class="n">1524</div><div class="t">fact may be brought to the attention of the Tribunal</div></div>
        <div class="r"><div class="n">1525</div><div class="t">and may be taken into account by the Tribunal</div></div>
        <div class="r"><div class="n">1526</div><div class="t">when allocating the costs of the arbitration as</div></div>
        <div class="r"><div class="n">1527</div><div class="t">between the parties.</div></div>
        <div class="r"><div class="n">1528</div><div class="t">(iv) The mediation shall not affect the right of either</div></div>
        <div class="r"><div class="n">1529</div><div class="t">party to seek such relief or take such steps as it</div></div>
        <div class="r"><div class="n">1530</div><div class="t">considers necessary to protect its interest.</div></div>
        <div class="r"><div class="n">1531</div><div class="t">(v) Either party may advise the Tribunal that they</div></div>
        <div class="r"><div class="n">1532</div><div class="t">have agreed to mediation. The arbitration</div></div>
        <div class="r"><div class="n">1533</div><div class="t">procedure shall continue during the conduct of</div></div>
        <div class="r"><div class="n">1534</div><div class="t">the mediation but the Tribunal may take the</div></div>
        <div class="r"><div class="n">1535</div><div class="t">mediation timetable into account when setting the</div></div>
        <div class="r"><div class="n">1536</div><div class="t">timetable for steps in the arbitration.</div></div>
        <div class="r"><div class="n">1537</div><div class="t">(vi) Unless otherwise agreed or specified in the</div></div>
        <div class="r"><div class="n">1538</div><div class="t">mediation terms, each party shall bearits own costs</div></div>
        <div class="r"><div class="n">1539</div><div class="t">incurred in the mediation and the parties shall share</div></div>
        <div class="r"><div class="n">1540</div><div class="t">equally the mediator’s costs and expenses.</div></div>
        <div class="r"><div class="n">1541</div><div class="t">(vii) The mediation process shall be without prejudice</div></div>
        <div class="r"><div class="n">1542</div><div class="t">and confidential and no information or documents</div></div>
        <div class="r"><div class="n">1543</div><div class="t">disclosed during it shall be revealed to the Tribunal</div></div>
        <div class="r"><div class="n">1544</div><div class="t">except to the extent that they are disclosable under</div></div>
        <div class="r"><div class="n">1545</div><div class="t">the law and procedure governing the arbitration.</div></div>
        <div class="r"><div class="n">1546</div><div class="t">(Note: The parties should be aware that the mediation</div></div>
        <div class="r"><div class="n">1547</div><div class="t">process may not necessarily interrupt time limits.)</div></div>
        <div class="r"><div class="n">1548</div><div class="t"><span class="b">(e)</span> If Box 32 in PART I is not appropriately filled in,</div></div>
        <div class="r"><div class="n">1549</div><div class="t">sub-clause 26(a) of this Clause shall apply. Sub-clause</div></div>
        <div class="r"><div class="n">1550</div><div class="t">26(d) shall apply in all cases.</div></div>
        <div class="r"><div class="n">1551</div><div class="t">*) Sub-clauses 26(a), 26(b) and 26(c) are alternatives;</div></div>
        <div class="r"><div class="n">1552</div><div class="t">indicate alternative agreed in Box 32.</div></div>
        <div class="r"><div class="n">1553</div><div class="t h">27. Commission</div></div>
        <div class="r"><div class="n">1554</div><div class="t">The Owners shall pay a commission at the rate stated</div></div>
        <div class="r"><div class="n">1555</div><div class="t">in Box 33 to the Broker(s) stated in Box 33 on any hire</div></div>
        <div class="r"><div class="n">1556</div><div class="t">paid under this Charter Party or any continuation or</div></div>
        <div class="r"><div class="n">1557</div><div class="t">extension thereof. If the full hire is not paid owing to</div></div>
        <div class="r"><div class="n">1558</div><div class="t">breach of Charter Party by either of the parties the</div></div>
        <div class="r"><div class="n">1559</div><div class="t">party liable therefor shall indemnify the Brokers against</div></div>
        <div class="r"><div class="n">1560</div><div class="t">their loss of commission.</div></div>
        <div class="r"><div class="n">1561</div><div class="t">Should the parties agree to cancel this Charter Party,</div></div>
        <div class="r"><div class="n">1562</div><div class="t">the Owners shall indemnify the Brokers against any</div></div>
        <div class="r"><div class="n">1563</div><div class="t">loss of commission but in such case the commission</div></div>
        <div class="r"><div class="n">1564</div><div class="t">shall not exceed the brokerage on one year’s hire.</div></div>
        <div class="r"><div class="n">1565</div><div class="t">In signing this Charter Party the Owners acknowledge</div></div>
        <div class="r"><div class="n">1566</div><div class="t">their agreement with the Brokers to pay the commissions</div></div>
        <div class="r"><div class="n">1567</div><div class="t">described in this Clause.</div></div>
        <div class="r"><div class="n">1568</div><div class="t h">28. BIMCO Notices Clause</div></div>
        <div class="r"><div class="n">1569</div><div class="t"><span class="b">(a)</span> All notices given by either party or their agents to</div></div>
        <div class="r"><div class="n">1570</div><div class="t">the other party or their agents in accordance with the</div></div>
        <div class="r"><div class="n">1571</div><div class="t">provisions of this Charter Party shall be in writing.</div></div>
        <div class="r"><div class="n">1572</div><div class="t"><span class="b">(b)</span> For the purposes of this Charter Party, “in writing”</div></div>
        <div class="r"><div class="n">1573</div><div class="t">shall mean any method of legible communication. A</div></div>
        <div class="r"><div class="n">1574</div><div class="t">notice may be given by any effective means including,</div></div>
        <div class="r"><div class="n">1575</div><div class="t">but not limited to, cable, telex, fax, e-mail, registered or</div></div>
        <div class="r"><div class="n">1576</div><div class="t">recorded mail, or by personal service.</div></div>
    </div>
</div>


<!-- ================= PAGE 15: PART III HEADER ================= -->
<div class="page">
    <div class="part2-title">PART III<br>BOXTIME 2004 Standard Time Charter Party for Container Vessels</div>
    <div style="height: 500px; display: flex; align-items: center; justify-content: center; font-style: italic; color: #666;">
        (Additional Clauses / Attachments)
    </div>
</div>

</body>
</html>