

<style>
.ngdialog-content{
width: 50% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}
#container {
    height:50;
    width:100%;
}
.booking-request-video-player {
    width: 100%;
    height: 480px;
    margin: 0 auto;
}

.padding-number-align 
{
padding: 1px 3px !important;
}
.disable_select{
	  pointer-events: none;
}
.disable_select .selectivity-single-select-input{    
background: none;

}
/* .htDimmed { 
background:red !important;
color:#fff !important;
} */
.htDimmed {
  color:blue !important;
}
.htDimmed + .htDimmed,.htDimmed:nth-child(3), th+.htDimmed {
    background: rgba(13, 148, 136, 0.45) !important ;
    color:#000 !important;
}
.wtSpreader .listbox{
background:#eee !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales And Marketing</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Customer Service Department</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.bookingrequest.list">Booking Request </a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.bookingrequest.add">Add</a>
    </li>
   </ol>
  </div>
   <marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();"  scrolldelay="100" 
  >Latest Changes:- <span style="color :#0C690C"><i style="color: #FF0000">Shipment</i> is Mandatory for Singapore Service.</span> Please Click  <i style="color: #0000FF">Submit button</i> after selecting <span style="color :#0C690C"> POL </span> to <i style="color: #0000FF">Load/Save </i> Bookings . Also Included  <span style="color :#0C690C"> Multiple POD </span> to filter Bookings. </marquee>
 <input type="hidden" value="F0140" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="bookingRequestForm" novalidate>
    <div class="row book-widget-row">
     <div class="col-md-2" ng-if="!bookingRequest.isEdit">
      <fieldset>
       <div class="form-group"   >
       <label class="col-md-3 control-label">Date</label>
       <div class="col-md-9">
        <ng-bs3-datepicker data-ng-model="bookingRequest.bookReqDt" name="bookReqDt" id="bookReqDt"  />
      <label class="control-label text-left"  id="bookReqDt" name="bookReqDt" data-ng-model="bookingRequest.bookReqDt">{{bookingRequest.bookReqDt}}</label>
        </div>
      </div> 
      </fieldset>
     </div>
     <div class="col-md-2" >
      <fieldset>
       	<div class="form-group form-group-label-left" >
        <label class="col-md-3  control-label">Vessel</label>
        <div class="col-md-9 inputGroupContainer" >
                     <selectivity list="vesselList" ng-model="bookingRequest.vesselId"
             property="bookingRequest.vesselId" id="vesselId"   object="vesselId"  name="vesselId"
             validation="required" friendly-name="Vessel Name" form-name = "bookingRequestForm"
             data-ng-class={disable_select:(bookingRequest.isEdit)}
                     
             ></selectivity> 
        </div>
       </div>
       
      </fieldset>
     </div>
     <div class="col-md-2">
      <fieldset>
       	<div class="form-group form-group-label-left">
        <label class="col-md-3 control-label">Voyage</label>
        <div class="col-md-9 inputGroupContainer">
                        <selectivity list="voyageList" ng-model="bookingRequest.voyageNo"
             property="bookingRequest.voyageNo" id="voyageNo"  object="voyageNo"  name="voyageNo"
             validation="required" friendly-name="Voyage Name" form-name = "bookingRequestForm"
             data-ng-class={disable_select:(bookingRequest.isEdit)}
             ></selectivity> 
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-2">
      <fieldset>
            <div class="form-group form-group-label-left">
        <label class="col-md-3 control-label">Service</label>
      <div class="col-md-9 inputGroupContainer">
             <label class="control-label text-left">{{bookingRequest.sectorId}}</label>
                </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-2 ">
      <fieldset>
            <div class="form-group form-group-label-left">
        <label class="col-md-3 control-label">POL</label>
      <div class="col-md-9 inputGroupContainer">
             <select ng-model="pol" multiple="multiple"
              id="pol"  name="pol" ng-options="option for option in polList"
              >
             <!-- <option data-ng-repeat="option in polList" value="{{option}}" 
					    ></option> -->
             </select> 
                </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-2 ">
      <fieldset>
            <div class="form-group form-group-label-left">
        <label class="col-md-3 control-label">POD</label>
      <div class="col-md-9 inputGroupContainer">
            <!--  <selectivity list="podList" ng-model="pod"
             property="pod" id="pod"   name="pod"
             ></selectivity>  -->
              <select ng-model="pod" multiple="multiple" id="pod"  name="pod" ng-options="option for option in podList">
             </select>
                </div>
       </div>
      </fieldset>
     </div>
      <div class="col-md-2 ">
      <fieldset>
            <div class="form-group form-group-label-left">
        <label class="col-md-3 control-label">Slot</label>
      <div class="col-md-9 inputGroupContainer">
             <selectivity list="hansonslotList" ng-model="slot"
             property="slot" id="slot"   name="slot"
              form-name = "bookingRequestForm"
             ></selectivity> 
                </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-12" align="center">
      <fieldset>
      <div class="inputGroupContainer" >
            <button class="btn btn-success  btn-valid" type="button"  ng-disabled="polBasedLoad"
            data-ng-click="loadSubmitData()" >
        <i class="fa "></i> Submit
       </button>
      </div>
      </fieldset>
     </div>
      <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
     <div class="col-md-12 ">
      <fieldset>
      <div class="col-md-6"></div>
            <div class="form-group form-group-label-left col-md-6" ng-if="robList.length > 0">
       <button class="btn btn-info btn-sm" type="button" id="" style="margin-top: 9px" ng-click="viewRob();" data-toggle="collapse" data-target="#rob">
        <i class="fa "></i>
        ROB
       </button>
       </div>
      </fieldset>
     </div>
    </div>
      <div id="rob" class="row" ng-if="isRobView">
       <div class=" jarvis-content col-sm-12 col-md-12 col-lg-12">
        <div class="widget-body no-padding ">
         <div style="overflow-x: scroll; overflow-y: hidden;">
          <table id="dt_basic"  bordercolor="#808080" border="1" bgcolor="#ffffff" cellpadding="20">
           <thead class="dataTables-Main-Head" style="background: orange;">
            <tr>
             <th class="width_7 subTable-brs" style="text-align:center;" rowspan="2">MLO</th>
               <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">STACK</th>
             <th class="width_20 subTable-brs" rowspan="2" style="padding:10px;"> POL </th>
             <th class="width_20 subTable-brs" rowspan="2" style="padding:10px;"> POD </th>
             <th class="width_7 subTable-brs" rowspan="2" style="padding:10px;">SA</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">SUBSLOT</th>
             <th class="width_3 subTable-brs" style="padding:10px;">M20</th>
             <th class="width_3 subTable-brs" style="padding:10px;">M40</th>
             <th class="width_3 subTable-brs" style="padding:10px;">M45</th>
             <th class="width_3 subTable-brs" style="padding:10px;">D20</th>
             <th class="width_3 subTable-brs" style="padding:10px;">D40</th>
             <th class="width_3 subTable-brs" style="padding:10px;">D45</th>
             <th class="width_3 subTable-brs" style="padding:10px;">R20</th>
             <th class="width_3 subTable-brs" style="padding:10px;">R40</th>
             <th class="width_5 subTable-brs" style="padding:10px;">OOG20</th>
             <th class="width_5 subTable-brs" style="padding:10px;">OOG40</th>
             <th class="width_3 subTable-brs" style="padding:10px;">RI20</th>
             <th class="width_3 subTable-brs" style="padding:10px;">RI40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">MH40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">DH40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">RH40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">DI20</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">DI40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">MI20</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">MI40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">FL20</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">FL40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">51_20</th>
              <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">51_40</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">TOTAL_TEUS</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">WEIGHT</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">SL</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">REMARKS</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">WO</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">INVOICE_TO</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">IMCHARGE</th>
             <th class="width_10 subTable-brs" rowspan="2" style="padding:10px;">SHIPMENT</th>
            </tr>
           </thead>
           <tbody>
            <tr data-ng-repeat="(trIndex, objLoadingSummary) in robList">
             <td>{{objLoadingSummary.mlo}}</td>
               <td>{{objLoadingSummary.stackCode}}</td>
               <td class="width_20   padding-number-align text-center">{{objLoadingSummary.pol}}</td>
               <td class="width_20   padding-number-align text-center">{{objLoadingSummary.pod}}</td>
             <td class="text-center">{{objLoadingSummary.slotShortName}}</td>
             <td class="text-center">{{objLoadingSummary.subslotShortName}}</td>
             <td class="text-center">{{objLoadingSummary.m20}}</td>
             <td class="text-center">{{objLoadingSummary.m40}}</td>
             <td class="text-center">{{objLoadingSummary.m45}}</td>
             <td class="text-center">{{objLoadingSummary.d20}}</td>
             <td class="text-center">{{objLoadingSummary.d40}}</td>
             <td class="text-center">{{objLoadingSummary.d45}}</td>
             <td class="text-center">{{objLoadingSummary.r20}}</td>
             <td class="text-center">{{objLoadingSummary.r40}}</td>
             <td class="text-center">{{objLoadingSummary.oog20}}</td>
             <td class="text-center">{{objLoadingSummary.oog40}}</td>
             <td class="text-center">{{objLoadingSummary.ri20}}</td>
             <td class="text-center">{{objLoadingSummary.ri40}}</td>
             <td class="text-center">{{objLoadingSummary.mh40}}</td>
             <td class="text-center">{{objLoadingSummary.dh40}}</td>
             <td class="text-center">{{objLoadingSummary.rh40}}</td>
             <td class="text-center">{{objLoadingSummary.di20}}</td>
             <td class="text-center">{{objLoadingSummary.di40}}</td>
             <td class="text-center">{{objLoadingSummary.mi20}}</td>
             <td class="text-center">{{objLoadingSummary.mi40}}</td>
             <td class="text-center">{{objLoadingSummary.flexi20}}</td>
             <td class="text-center">{{objLoadingSummary.flexi40}}</td>
             <td class="text-center">{{objLoadingSummary.im51_20}}</td>
             <td class="text-center">{{objLoadingSummary.im51_40}}</td>
              <td class="text-center">{{objLoadingSummary.totTues}}</td>
             <td class="text-center">{{objLoadingSummary.weight}}</td>
             <td class="text-center">{{objLoadingSummary.oogsl}}</td>
             <td class="text-center">{{objLoadingSummary.remarks}}</td>
             <td class="text-center">{{objLoadingSummary.wo}}</td>
             <td class="text-center">{{objLoadingSummary.invoiceToShort}}</td>
             <td class="text-center">{{objLoadingSummary.imCharge}}</td>
             <td class="text-center">{{objLoadingSummary.shipment}}</td>
            </tr>
           </tbody>
          </table>
         </div>
        </div>
       </div>
      </div>
 <!--    handsontable -->
    <div class="well book-widget-well">
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
         <div style="overflow: scroll; height: 600px; width: 100% ;overflow-x: hidden;overflow-y: hidden;">
       <div id="bookingRequestHandson" class="handsontable"></div>
      </div>
     </div>
     </div>
     <div class="row">
      <div class=" col-md-2">
       <button class="btn btn-primary btn-sm" type="button" id="addRow" style="margin-top: 9px;">
        <i class="fa fa-plus"></i>
        Add row
       </button>
       <button class="btn btn-danger btn-sm" type="button" id="deleteRow" style="margin-top: 9px;">
        <i class="fa fa-trash-o"></i>
        Delete Row
       </button>
      </div>
                 <div class="col-md-10">
       <div class="row">
       <div class="col-md-5">
       </div>
        <div class="col-md-7">
           <div class="table-responsive" style="margin-top: 9px;margin-left: 50px;">
     <table>
          <thead>
        <tr>
        <th class = " subTable-brs" style="text-align: center">M20</th>
          <th class = "width_6 subTable-brs" style="text-align: center"> M40</th>
        <th  class = " width_6 subTable-brs" style="text-align: center"> M45</th>
        <th  class = " width_6 subTable-brs" style="text-align: center"> D20</th>
        <th  class = " width_6 subTable-brs "style="text-align: center"> D40</th>
        <th class = " width_6 subTable-brs" style="text-align: center"> D45</th>
        <th class = " width_6 subTable-brs" style="text-align: center"> R20</th>
        <th class = "  width_6  subTable-brs" style="text-align: center"> R40</th>
        <th class = "width_5 subTable-brs" style="text-align: center">OOG20</th>
        <th class = "width_5 subTable-brs" style="text-align: center">OOG40</th>
         <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">R120</th>
           <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">R140</th>
            <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">MH40</th>
             <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">DH40</th>
              <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">RH40</th>
               <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">DI20</th>
                <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">DI40</th>
                 <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">MI20</th>
                  <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">MI40</th>
                  <th class = "width_5 subTable-brs" style="text-align: center;padding:5px;">FL20</th>
                   <th class = "width_6 subTable-brs" style="text-align: center;padding:5px;">FL40</th>
                    <th class = "width_6 subTable-brs" style="text-align: center;padding:5px;">51_20</th>
                    <th class = "width_6 subTable-brs" style="text-align: center;padding:5px;">51_40</th>
                    <th class = "width_6 subTable-brs" style="text-align: center;padding:5px;">SL</th>
        </tr>
       </thead>
       <tbody>
        <tr>
            <td class="width_6 subTable-brs  padding-number-align text-right"><span ng-if="bookingRequest.tm20">{{bookingRequest.tm20}}</span><span ng-if="!bookingRequest.tm20">0</span></td>
            <td class="width_6 subTable-brs  padding-number-align text-right"><span ng-if="bookingRequest.tm40">{{bookingRequest.tm40}}</span><span ng-if="!bookingRequest.tm40">0</span></td>
             <td class="width_6 subTable-brs  padding-number-align text-right"><span ng-if="bookingRequest.tm45">{{bookingRequest.tm45}}</span><span ng-if="!bookingRequest.tm45">0</span></td>
             <td class="width_6 subTable-brs  padding-number-align text-right"><span ng-if="bookingRequest.td20">{{bookingRequest.td20}}</span><span ng-if="!bookingRequest.td20">0</span></td>
              <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="bookingRequest.td40">{{bookingRequest.td40}}</span><span ng-if="!bookingRequest.td40">0</span></td>
              <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="bookingRequest.td45">{{bookingRequest.td45}}</span><span ng-if="!bookingRequest.td45">0</span></td>
              <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tr20">{{bookingRequest.tr20}}</span><span ng-if="!bookingRequest.tr20">0</span></td>
                 <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tr40">{{bookingRequest.tr40}}</span><span ng-if="!bookingRequest.tr40">0</span></td>                 
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.toog20">{{bookingRequest.toog20}}</span><span ng-if="!bookingRequest.toog20">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.toog40">{{bookingRequest.toog40}}</span><span ng-if="!bookingRequest.toog40">0</span></td>
   <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tri20">{{bookingRequest.tri20}}</span><span ng-if="!bookingRequest.tri20">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tri40">{{bookingRequest.tri40}}</span><span ng-if="!bookingRequest.tri40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tmh40">{{bookingRequest.tmh40}}</span><span ng-if="!bookingRequest.tmh40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tdh40">{{bookingRequest.tdh40}}</span><span ng-if="!bookingRequest.tdh40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.trh40">{{bookingRequest.trh40}}</span><span ng-if="!bookingRequest.trh40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tdi20">{{bookingRequest.tdi20}}</span><span ng-if="!bookingRequest.tdi20">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tdi40">{{bookingRequest.tdi40}}</span><span ng-if="!bookingRequest.tdi40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tmi20">{{bookingRequest.tmi20}}</span><span ng-if="!bookingRequest.tmi20">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tmi40">{{bookingRequest.tmi40}}</span><span ng-if="!bookingRequest.tmi40">0</span></td>
  <td class="width_5 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tflexi20">{{bookingRequest.tflexi20}}</span><span ng-if="!bookingRequest.tflexi20">0</span></td>
  <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tflexi40">{{bookingRequest.tflexi40}}</span><span ng-if="!bookingRequest.tflexi40">0</span></td>
  <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tim51_20">{{bookingRequest.tim51_20}}</span><span ng-if="!bookingRequest.tim51_20">0</span></td>
  <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.tim51_40">{{bookingRequest.tim51_40}}</span><span ng-if="!bookingRequest.tim51_40">0</span></td>
  <td class="width_6 subTable-brs  padding-number-align text-right" ><span ng-if="bookingRequest.toogsl">{{bookingRequest.toogsl}}</span><span ng-if="!bookingRequest.toogsl">0</span></td>
       
        </tr>
       </tbody>
       </table>
     </div>
     </div>
     </div>
     </div>
     <div class="col-md-5" style="font-size: 11px;padding: 0;color:red;">
     	<span> * To Remove a row , please select the respective row right click and click on "Remove row"</span>
        <span style="white-space: nowrap;">* For Multi Stack Don't select from dropdown,Please type comma separated stack name(AACO,STT,AAHOWN)</span>
         <span style="width:15px;height:15px;float:left; background: rgba(13, 148, 136, 0.45) !important ;"></span><span> * Transhipment assigned or loaded for this booking.</span>
     </div>
           <div class="col-md-7">
       <div class="row">
        <div class="col-md-12">
           <div class="table-responsive" style="margin-top: 9px; margin-left: 212px;">
     <table>
          <thead>
          
	<tr>
	<th class = "width_5 subTable-brs text-center" colspan="4">EMPTY</th>
	<th class = "width_5 subTable-brs text-center" colspan="4">LADEN</th>
	<th class = "width_5 subTable-brs text-center" colspan="5">TOTAL</th>
	</tr>
        <tr>
        <th  class = "width_5 subTable-brs">20'S</th>
        <th  class = "width_5 subTable-brs">40'S</th>
        <th  class = "width_5 subTable-brs">TEU</th>
            <th class = "width_5 subTable-brs">MOVES</th>
            <th  class = "width_5 subTable-brs">20'S</th>
        <th  class = "width_5 subTable-brs">40'S</th>
        <th  class = "width_5 subTable-brs">TEU</th>
            <th class = "width_5 subTable-brs">MOVES</th>
            <th  class = "width_5 subTable-brs">20'S</th>
        <th  class = "width_5 subTable-brs">40'S</th>
        <th  class = "width_5 subTable-brs">SL</th>
        <th  class = "width_5 subTable-brs">TEU</th>
            <th class = "width_5 subTable-brs">MOVES</th>
        </tr>
       </thead>
       <tbody>
        <tr>
         <td class="width_6 subTable-brs  padding-number-align text-right">
         <span ng-if="bookingRequest.tm20">{{bookingRequest.tm20}}</span>
         <span ng-if="!bookingRequest.tm20">0</span>
         </td>
          <td class="width_6 subTable-brs  padding-number-align text-right">
          <span >{{bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1}}
          </span>
          </td>
           <td class="width_6 subTable-brs  padding-number-align text-right">
           <span>{{bookingRequest.tm20 *1 + (bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1) * 2 }}
           </span>
           </td>
            <td class="width_6 subTable-brs  padding-number-align text-right">
            <span>{{bookingRequest.tm20 *1 + (bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1) }}</span>
            </td>
             <td class="width_6 subTable-brs  padding-number-align text-right">
             <span>{{bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1}}</span>
             </td>
              <td class="width_6 subTable-brs  padding-number-align text-right">
              <span >{{bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1}}</span>
             </td>
               <td class="width_6 subTable-brs  padding-number-align text-right">
               <span>{{(bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1) 
               + (bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1) * 2}}</span>
              
               </td>
                <td class="width_6 subTable-brs  padding-number-align text-right">
                <span>{{(bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1) 
               + (bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1) }}</span>
               </td>
                 <td class="width_6 subTable-brs  padding-number-align text-right">
                 <span>{{bookingRequest.tm20 * 1 + bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1}}</span>
               </td>
                  <td class="width_6 subTable-brs  padding-number-align text-right">
                  <span>{{bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1 + bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1}}</span>
                 </td>
                   <td class="width_6 subTable-brs  padding-number-align text-right">
                   <span>{{bookingRequest.toogsl}}</span></td>
                    <td class="width_6 subTable-brs  padding-number-align text-right">
                    <span>{{(bookingRequest.toogsl * 1 + bookingRequest.tm20 *1 + (bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1) * 2) +
                    (bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1) 
               + (bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1) * 2}}</span></td>
                     <td class="width_6 subTable-brs  padding-number-align text-right">
                     <span>{{(bookingRequest.tm20 *1 + bookingRequest.tm40 * 1 + bookingRequest.tm45 * 1) + 
                    (bookingRequest.td20 * 1 + bookingRequest.tr20 * 1 + bookingRequest.toog20 * 1 + bookingRequest.tri20 * 1 + bookingRequest.tflexi20 * 1 + bookingRequest.tim51_20 * 1) 
               + (bookingRequest.td40 * 1 + bookingRequest.td45 * 1 + bookingRequest.tr40 * 1 + bookingRequest.toog40 * 1 + bookingRequest.tri40 * 1 + bookingRequest.tflexi40 * 1 + bookingRequest.tim51_40 * 1)}}</span></td>
            
       </tbody>
       </table>
     </div>
     </div>
     </div>
     </div>
    </div>
    </div>
       <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button id="add" ng-model="add" class="btn btn-success btn-sm" type="submit" ng-if="!bookingRequest.isEdit"  data-ng-click="validate(bookingRequestForm,bookingRequest)">
        <i class="fa fa-save"></i> Save
       </button>
       <button  id="update"  class="btn btn-success btn-sm" type="submit" ng-if="bookingRequest.isEdit" data-ng-click= "validate(bookingRequestForm,bookingRequest)"
        type="submit">
        <i class="fa fa-save"></i> Update
       </button>
              <button class="btn btn-success btn-sm" type="button" id="cancel" ng-click="cancel();">
        <i class="fa fa-close"></i> Go To List
       </button>
<!--        <button class="btn btn-danger btn-sm" type="button" id="cancel" ng-click="cancel();">
        <i class="fa fa-close"></i> Cancel
       </button> -->
  
      </div>
     </div>
     </div>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
	     <div class="col-sm-6 col-md-6 col-lg-6">
			<div class="table-responsive width_100 padding-top-20 ">
        <table class="table table-striped table-hover">
       <tbody st-table="displayedCollection" st-safe-src="allocationList">
        <tr>
           <th class="subTable-brs text-center" colspan=12>Vessel Allocation({{bookingRequest.sectorId}}) - {{vesselcapacity}}</th>
         </tr>
         <tr>
             <th rowspan=2 colspan=2 class="subTable-brs text-center">JV Share</th>
         <th rowspan=2 colspan=2 class="subTable-brs text-center">Slot</th>
         <th colspan=2 class="subTable-brs text-center">Allocation</th>
              <th colspan=2 class="subTable-brs text-center">Loadings</th>
         <th colspan=2  class="subTable-brs text-center">Utilization</th>
        </tr>
        <tr>
        <th class="width_2 subTable-brs text-center">Teus</th>
         <th class="width_2 subTable-brs text-center">Tons</th>
                <th class="width_2 subTable-brs text-center">Teus</th>
                <th class="width_2 subTable-brs text-center">Tons</th>
         <th class="width_2 subTable-brs text-center">Teus</th>
         <th class="width_2 subTable-brs text-center">Tons</th>
         
        </tr>  
        <tr ng-repeat="objallocation in displayedCollection track by $index">
              <td class="width_2 subTable-brs" colspan=2>{{objallocation.slotallocpercentage | number:2}}</td>
         <td class="width_2 subTable-brs" colspan=2>{{objallocation.slotName}}</td>
         <td class="width_2 subTable-brs">{{objallocation.slotallocteus | number:2}}</td>
         <td class="width_2 subTable-brs">{{objallocation.slotallocweight}}</td>
         <td class="width_2 subTable-brs">{{objallocation.slotutilteus}}</td>
          <td class="width_2 subTable-brs">{{objallocation.slotutilweight | number:2}}</td>
                  <td class="width_2 subTable-brs">{{objallocation.slotutilpercentage | number:2}}</td> 
         <td class="width_2 subTable-brs">{{objallocation.slotweightpercentage | number:2}}</td>  
        </tr> 
        </tbody>
        </table>
	<table class="table table-striped table-hover">
        <tbody st-table="displayedCollection1" st-safe-src="priorityList">
        <tr>
        <th class="subTable-brs text-center" colspan=16 >Priority Loading</th>
        </tr>
       <tr>
       <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">Customer</td>
       <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">POL</td>
       <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">Teus</th>
         <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">Weight</th>
         <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">Teus</th>
         <th rowspan=2 colspan=2 class="width_2 subTable-brs text-center">Weight</th>
         <th colspan=2  class="subTable-brs text-center">Utilization %</th>
         </tr>
         <tr>
         <th class="width_2 subTable-brs text-center"> % </th>
         <th class="width_2 subTable-brs text-center"> % </th>
         </tr>
          <tr ng-repeat="objpriority in displayedCollection1 track by $index">
         <td colspan=2 class="width_2 subTable-brs">{{objpriority.customer}}</td>
         <td colspan=2 class="width_2 subTable-brs">{{objpriority.pol}}</td>
         <td colspan=2 class="width_2 subTable-brs">{{objpriority.priorityallocteus}}</td>
         <td colspan=2 class="width_2 subTable-brs">{{objpriority.priorityallocweight}}</td>
         <td colspan=2 class="width_2 subTable-brs">{{objpriority.priorityutilteus}}</td>
          <td colspan=2 class="width_2 subTable-brs">{{objpriority.priorityutilweight}}</td>
          <td class="width_2 subTable-brs">{{objpriority.priorityallocpercentage}}</td>
         <td class="width_2 subTable-brs">{{objpriority.priorityutilpercentage}}</td>
        </tr> 
       </tbody>
     </table>

     <table cellspacing="0" cellpadding="0"
          bordercolor="#808080" border="1" bgcolor="#ffffff"  ng-if="slotReportList.length > 0 " >
    <thead>
     <tr>
      <th class="width_6 text-center">POL</th>
      <th class="width_6 text-center">POD</th>
      <th class="width_12 text-center" colspan="4" ng-repeat="slothdr in slotheader">{{slothdr}}</th>
      <th class="width_6 text-center" colspan="4">Total</th>
     </tr>
     <tr class="width_12">
      <th colspan=2>&nbsp;</th>
      <th colspan="4" ng-repeat="slotReportList in slotheader">
       <table  class="width_100" id="bk_summary" >
        <tr>
         <th class="ng-binding width_6 text-center" align="right"> 20's</th>
         <th class="ng-binding width_6 text-center" align="right"> 40's</th>
         <th class="ng-binding width_6 text-center" align="right"> Tues</th>
         <th class="ng-binding width_6 text-center" align="right">Wt</th>
        </tr>
       </table>
      </th>
      <th>Total 20's</th>
      <th>Total 40's</th>
      <th>Total Tues</th>
      <th class="width_6">Total Wt</th>
     </tr>
    </thead>
    <tbody ng-repeat="slotReport in slotReportList">
     <tr>
     <td class="width_6   text-center"
        ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL  || slotReportList[$index].POD != slotReportList[$index-1].POD">{{
         slotReport.POL}}</td>
       <td class="width_6  text-center"
        ng-if="slotReportList[$index].POD != slotReportList[$index-1].POD || slotReportList[$index].POL != slotReportList[$index-1].POL">{{
         slotReport.POD}}</td>
      <!-- <td class="width_6">{{slotReport.POL}}</td>
      <td class="width_6">{{slotReport.POD}}</td> -->
      <td colspan="4" ng-repeat="slothed in slotheader">
       <table class="width_100" id="slotheadertd">
        <tr>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum20}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum40}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].totaltues}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].totlWeight}}</td>
        </tr>
       </table>
      </td>
      <td class="width_6  padding-number-align text-center " >{{slotReport.TOTAL.sum20}}</td>
      <td class="width_6  padding-number-align text-center ">{{slotReport.TOTAL.sum40}}</td>
      <td class="width_6  padding-number-align text-center ">{{slotReport.TOTAL.totaltues}}</td>
      <td class="width_6  padding-number-align text-center ">{{slotReport.TOTAL.totlWeight}}</td>
     </tr>
     <tr>
    </tbody>
    </table>
  </div><!-- //6 -->
	</div>
   <div class="col-sm-6 col-md-6 col-lg-6">       
         <div id="container"></div>       
</div>
</div>

	 </div>
   </form>
  </div>
 </div>
</div>