<style>
.table td {
	padding: 3px !important;
}

table.dataTable thead .sorting:after {
	content: "";
}

#formDiv .input-group-addon {
	display: none !important;
}

#formDiv .form-control {
	background-color: white !important;
	border: 0px !important;
}

#formDiv .b-grey {
	border: 0px !important;
}

#formDiv .form-label-control {
	line-height: 35px;
}

#formDiv .toggleBlock-currsor {
	cursor: pointer;
}
 
 .ngdialog-overlay{
 
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
     max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
 }
</style>
<div class="wrapper-md">
 <!--  <div class="panel panel-default panel-default-form">
 -->
 <!-- <div class="panel-heading panel-heading-form font-bold"> -->
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!-- <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Finance</a></li>
    <li><a>Control Screen</a></li>
    <li><a x-ui-sref="#">Estimates</a>
    </li>
   </ol> -->
  <!-- </div> -->
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body" id="formDiv">
   <section widget-grid id="widget-grid">
    <div class="row">
     <article class="col-sm-12">
      <div class="panel-body">
       <form class="form-horizontal" name="estimatesForm" novalidate>
        <div class="row">
         <div class="col-lg-12">
          <fieldset>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold"> Company </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.companyName}}</label> <input ng-hide="true" type="text" class="form-control input-sm"
               data-ng-model="estimates.companyCode" />
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Vessel </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.vesselName}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-3">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Voyage </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.voyageId}}</label>
             
             </div>
            </div>
           </div>
              <div class="col-lg-1">
                 <i class="fa fa-refresh text-primary" style="color:red;"
									style="cursor: pointer;"  ng-click="refreshCosting()"
									data-toggle="tooltip" data-original-title="Refresh Costing" tooltip></i>
            
           </div>
          </fieldset>
         </div>
         <div class="col-lg-12">
          <fieldset>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Service</label>
             <div class="col-md-6">
              <!-- <input type="text" class="form-control input-sm"
                                                   data-ng-model="estimates.sectorName" /> -->
              <label class="col-md-4 form-control b-none" ng-bind="estimates.sectorName"></label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Activity </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.activity}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Vessel Operator </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.vesselOperator}}</label>
             </div>
            </div>
           </div>
          </fieldset>
         </div>
         <div class="col-lg-12">
          <fieldset>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Currency </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.currencyCode}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Exchange Rate </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.exchangeRate}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Entry Date </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.entryDate}}</label>
              <div class="input-group input-append date" id="tb_entryDate" ng-hide="true">
               <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="estimates.entryDate" name="entryDate" id="entryDate"> <span
                class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
               </span>
              </div>
             </div>
            </div>
           </div>
          </fieldset>
         </div>
         <div class="col-lg-12">
          <fieldset>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Expected RV Days </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.expectedRvDays}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Actual RV Days </label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.actualRvDays}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-4 control-label bold">Remarks</label>
             <div class="col-md-5">
              <label class="col-md-1 control-label text-nowrap">{{estimates.remarks}}</label>
             </div>
            </div>
           </div>
          </fieldset>
         </div>
         
         <div class="col-lg-12">
          <fieldset>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-5 control-label bold">Voyage Start Date</label>
             <div class="col-md-7">
              <label  class="control-label col-md-8">{{estimates.voyCommenceDt}}</label>
             </div>
            </div>
           </div>
           <div class="col-lg-4">
            <div class="form-group">
             <label class="col-md-5 control-label bold">Voyage End Date</label>
             <div class="col-md-7">
              <label  class="control-label col-md-8">{{estimates.voyCompletionDt}}</label>
             </div>
            </div>
           </div>
           
             <div class="col-lg-4">
                     <div class="form-group" >
								<label class="col-md-4 control-label bold" style="padding-right:6%">File Upload <span
									style="color: red;"> </span></label>
								<div class="col-md-8" style="margin-left:-4%">

										<div class="" 
											ng-repeat="(tIndex, filelist) in estimates.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{estimates.estimateCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport'+tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>
										
										

									
									</div>
								</div>
									</div>
           
          </fieldset>
         </div>
        </div>
        <div class="row">
         <div class="col-lg-9 div-center">
          <!-- <table class="table table-striped b-t b-light">
           <thead>
            <tr>
             <th colspan=4 class="text-center">Charter Cost</th>
            </tr>
           </thead>
           <tbody>
            <tr>
             <td class="width_20">Charter Hire Cost</td>
             <td class="width_30">
              <div class="col-xs-6">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.charterHireCost}}</label>
              </div>
             </td>
             <td class="width_20">Charter Remarks</td>
             <td class="width_30">
              <div class="col-xs-8">
                 <label class="col-md-1 control-label text-nowrap" >{{estimates.charterRemarks}}</label>
              </div>
             </td>
            </tr>
           </tbody>
           <thead>
            <tr>
             <th colspan=4 class="text-center">Bunker Cost Total ({{bunkerCostTotal | number:2}})</th>
            </tr>
           </thead>
           <tbody>
            <tr>
             <td class="width_20">Fuel Oil Cost</td>
             <td class="width_30">
              <div class="col-xs-6">              
                <label class="col-md-1 control-label text-nowrap" >{{estimates.fuelOilCost}}</label>
              </div>
             </td>
             <td class="width_20">Fuel Remarks</td>
             <td class="width_30">
              <div class="col-xs-8">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.fuelRemarks}}</label>
              </div>
             </td>
            </tr>
            <tr>
             <td class="width_20">Gas Oil Cost</td>
             <td class="width_30">
              <div class="col-xs-6">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.gasOilCost}}</label>
              </div>
             </td>
             <td class="width_20">Gas Remarks</td>
             <td class="width_30">
              <div class="col-xs-8">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.gastOilRemarks}}</label>
              </div>
             </td>
            </tr>
            <tr>
             <td class="width_20">Port Cost</td>
             <td class="width_30">
              <div class="col-xs-6">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.portCost}}</label>
              </div>
             </td>
             <td class="width_20">Port Remarks</td>
             <td class="width_30">
              <div class="col-xs-8">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.portRemarks}}</label>
              </div>
             </td>
            </tr>
            <tr>
             <td class="width_20">Agency Cost</td>
             <td class="width_30">
              <div class="col-xs-6">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.agencyCost}}</label>
              </div>
             </td>
             <td class="width_20">Agency Remarks</td>
             <td class="width_30">
              <div class="col-xs-8">
               <label class="col-md-1 control-label text-nowrap" >{{estimates.agencyRemarks}}</label>
              </div>
             </td>
            </tr>
            </tbody>
          </table>  
          -->
          <div class="table-responsive clear  div-center" ng-if="estimates.activity=='JV SLOT PURCHASE ACTIVITY' || estimates.activity=='SLOT PURCHASE OPERATIONS' && slotCostTotal > 0">
        
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
             <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.slotcostcheckap" ng-click="slotCostApCheckAll()"></th>
          <!--    <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.slotcostcheck"></th> -->
             <th colspan=1 class="width_10 text-center" ng-click="toggleBlock('slotBlock')">POL</th>
             <th colspan=1 class="width_10 text-center" ng-click="toggleBlock('slotBlock')">POD</th>
             <th colspan=1 class="width_25 text-center" ng-click="toggleBlock('slotBlock')">Slot Cost Total ({{slotCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('slotBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Journal No</th>
             <th class="width_5">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="slotBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.slotCostList" ng-controller="tableCtrl">
             <tr ng-if = "row.bcAmount > 0">
              <td class="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-2">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_10">
               <div class="col-xs-2">
                <label class="col-md-1 control-label text-nowrap">{{row.pod}}</label>
               </div>
              </td>
              <td class="width_25">
               <div class="col-xs-6">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" readonly="readonly" />
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-11">
                <!-- <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea> -->
                <label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.journalNo}}</label>
              </td>
              <td class="width_3"> <button ng-click="getSlotCostDtl(row)" 
          class="btn btn-sm  btn-primary" type="button"
          data-toggle="tooltip" title="View Slot Cost" ng-disabled="disabled">
         <i class="fa fa-list-alt"></i>
         </button> 
         <br>
           <br>
         <button ng-click="slotcostExcel(row)" 
          class="btn btn-sm  btn-info" type="button"
          data-toggle="tooltip" title="Excel Slot Cost" ng-disabled="disabled">
         <i class="fa fa-file-excel-o"></i>
         </button>
         </td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "agentCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
             <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.agentcostcheckap" ng-click="agencyCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('agencyBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('agencyBlock')">Agency Cost Total ({{agentCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('agencyBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="agencyBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.agencyCostList" ng-controller="tableCtrl">
             <tr ng-if = "row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" readonly="readonly" />
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
                <!-- <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea> -->
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "monitoringCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
              <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.monitoringcostcheckap" ng-click="monitoringCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('monitoringBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('monitoringBlock')">Agency Monitoring Fee ({{monitoringCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('monitoringBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="monitoringBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.monitoringCostList" ng-controller="tableCtrl">
             <tr ng-if = "row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" readonly="readonly" />
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <label class="col-md-1 control-label text-nowrap">{{row.otherRemarks}}</label>
                <!-- <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea> -->
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "ipCostTotal > 0">
           <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
        	 <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.thccostcheckap" ng-click="thcCostApCheckAll()">
             </th>
             <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('thcBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('thcBlock')">THC Cost Total ({{thcCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('thcBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="thciraqBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.ipastevedoringCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
            
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
               <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('agent','')" />
              </div> 
                <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''"> 
                 <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/> 
            </div> 
           <!--     <div class="col-xs-6" >
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div> -->
              </td>
              
               <td class="width_20">
            
               
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''"> 
                    <label class="form-control input-sm text-right">-</label>          
                </div> 
                  <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''"> 
                 <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmountApproved" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/> 
            </div> 
     
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                 <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>        
          
         <!--  <div class="table-responsive clear col-lg-9 div-center"> -->
         <div ng-if = "thcCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
    		 <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.thccostcheckap" ng-click="thcCostApCheckAll()">
             </th>
             <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('thcBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('thcBlock')">THC Cost Total ({{thcCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('thcBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="thcBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.thcCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
                 <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''"> 
                  <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>  
                 </div>  
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''" >
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          
          
          
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "termCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
             <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.termcalcostcheckap" ng-click="termCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.termcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('termBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('termBlock')">Terminal Stevedore Cost Total ({{termCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('termBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="termBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.termCostList" ng-controller="tableCtrl">
             <tr ng-if = "row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "tallyCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
                  <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.tallycalcostcheckap" ng-click="tallyCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.tallycalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('tallyBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tallyBlock')">Tally Cost Total ({{tallyCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tallyBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="tallyBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.tallyCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         <!-- TALLY EDI -->
         <div class="table-responsive clear col-lg-9 div-center"  ng-if = "tallyEdiCostTotal > 0">
         <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
           <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.tallyedicalcostcheckap" ng-click="tallyEdiCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.tallycalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('tallyEdiBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tallyEdiBlock')">Tally Edi Cost Total ({{tallyEdiCostTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tallyEdiBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tallyEdiBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="tallyEdiBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.tallyEdiCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          <!-- ITT CHARGES -->
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "ittChargesCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
            <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.ittchargescalcostcheckap" ng-click="ittChargesCostApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.ittchargescalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('ittChargesBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittChargesBlock')">ITT Charges Cost Total ({{ittChargesCostTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittChargesBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittChargesBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="ittChargesBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.ittChargesCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div> 
           <!-- LASHING/UNLASHING -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "lashingUnlashingTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
             <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.lashingunlashingcalcostcheckap" ng-click="lashingUnlashingApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.lashingunlashingcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('lashingUnlashingBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingUnlashingBlock')">Lashing Unlashing Total ({{lashingUnlashingTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingUnlashingBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingUnlashingBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="lashingUnlashingBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.lashingUnlashingList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div> 
          <!-- DARDANELLES -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "dardanellesTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.dardanellescalcostcheckap" ng-click="dardanellesApCheckAll()">
             </th>
             <!--  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.dardanellescalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('dardanellesBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('dardanellesBlock')">Dardanelles Total ({{dardanellesTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('dardanellesBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('dardanellesBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="dardanellesBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.dardanellesList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
               <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div> 
          <!-- PORT CHANGE CHARGE -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "portChangeChargeTotal > 0">
         <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
           <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.portchangechargecalcostcheckap" ng-click="portChangeChargeApCheckAll()">
             </th>
             <!--  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.portchangechargecalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('portChangeChargeBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('portChangeChargeBlock')">Port Change Charge Total ({{portChangeChargeTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('portChangeChargeBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('portChangeChargeBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="portChangeChargeBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.portChangeChargeList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         <!-- STATE AGENT EMPTY MONITORING -->
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "stateAgentEmptyMonitoringTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
              <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.stateagentemptymonitoringcalcostcheckap" ng-click="stateAgentEmptyMonitoringApCheckAll()">
             </th>
             <!--  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.stateagentemptymonitoringcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">State Agent Empty Monitoring Total ({{stateAgentEmptyMonitoringTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('stateAgentEmptyMonitoringBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="stateAgentEmptyMonitoringBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.stateAgentEmptyMonitoringList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
          <!-- ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162) -->
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "tsCostPrivateVendorTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
              <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.tsCostPrivateVendorcalcostcheckap" ng-click="tsCostPrivateVendorApCheckAll()">
             </th>
             <!--  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.stateagentemptymonitoringcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('tsCostPrivateVendorBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tsCostPrivateVendorBlock')">T/S COST FOR PRIVATE VENDOR TOTAL ({{tsCostPrivateVendorTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tsCostPrivateVendorBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('tsCostPrivateVendorBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="tsCostPrivateVendorBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.tsCostPrivateVendorList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         <!-- Freight Tax CHARGE -->
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "freightTaxChargeTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
           <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.freightTaxListChargecheckap" ng-click="freightTaxChargeApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.freightTaxListChargecheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('freightTaxChargeBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('freightTaxChargeBlock')">Freight Tax Charge Total ({{freightTaxChargeTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('freightTaxChargeBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('freightTaxChargeBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="freightTaxChargeBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.freightTaxListChargeList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                 <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         
         <!-- AQABA Cost CHARGE -->
         
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "aqabaCostChargeTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.aqabaPortListChargecheckap" ng-click="AQABACostChargeApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.aqabaPortListChargecheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('AQABACostChargeBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('AQABACostChargeBlock')">AQABA Cost Charge Total ({{aqabaCostChargeTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('AQABACostChargeBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('AQABACostChargeBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="AQABACostChargeBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.aqabaPortListChargeList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         <!-- SUEZ CANAL TRANSIT CHARGES -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "suezCanalTransitChargesTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
              <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.suezcanaltransitchargescalcostcheckap" ng-click="suezCanalTransitChargesApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.suezcanaltransitchargescalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('suezCanalTransitChargesBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('suezCanalTransitChargesBlock')">Suez Canal Transit Charges Total ({{suezCanalTransitChargesTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('suezCanalTransitChargesBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('suezCanalTransitChargesBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="suezCanalTransitChargesBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.suezCanalTransitChargesList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
         </div>
         
         <!-- RESTOW COST BUDGETED START -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "reStowCostBudgetedTotal > 0">
         <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
            <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.restowcostbudgetedcalcostcheckap" ng-click="reStowCostUnbudgetedApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.restowcostbudgetedcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('reStowCostBudgetedBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('reStowCostBudgetedBlock')">Re-Stow Cost(Budgeted) Total ({{reStowCostBudgetedTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('reStowCostBudgetedBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('reStowCostBudgetedBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="reStowCostBudgetedBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.reStowCostBudgetedList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
         <!-- RESTOW COST BUDGETED END -->
         
         <!-- ITT COST BUDGETED START -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "ittCostBudgetedTotal > 0">
         <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.ittcostbudgetedcalcostcheckap" ng-click="ittCostUnbudgetedApCheckAll()">
             </th>
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.ittcostbudgetedcalcostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('ittCostBudgetedBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittCostBudgetedBlock')">Itt Cost(Budgeted) Total ({{ittCostBudgetedTotal | number:2}})</th>
                <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittCostBudgetedBlock')">Approved Estimate</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('ittCostBudgetedBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="ittCostBudgetedBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.ittCostBudgetedList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_10">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_20">
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm text-right" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmount}}</label>
               </div>
              </td>
              
              <td class="width_20">
              
               <div class="col-xs-10" ng-if="row.journalNo==null || row.journalNo==''">
                <label class="form-control input-sm text-right">-</label>
               </div>
                <div class="col-xs-10" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="form-control input-sm text-right">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-20">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
         <!-- ITT COST BUDGETED END -->
         
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "agencyCostTotal > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.agencycostcheckap" ng-click="agencycrcCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.agencycostcheck"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('agencycrcBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('agencycrcBlock')">Agency Crc Total ({{agencyCostTotal | number:2}})</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('agencycrcBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="agencycrcBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.agencycrcCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
               <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          <!-- lashing -->
          <div class="table-responsive clear col-lg-9 div-center" ng-if = "lashCostTotal > 0">
           <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.lascalcostcheckap" ng-click="lashingCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.lascalcostcheckap"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('lashingBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingBlock')">Lashing ({{lashCostTotal | number:2}})</th>
                
              <!--   <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingBlock')">Approved Estimate</th> -->
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('lashingBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="lashingBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.lashCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              
               <td class="width_30">
             
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
                  <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
          </div>
          
         <!--  overtime charges estimates.vesselOperator=='MARSALINER' && -->
         <!-- overtime -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if="estimates.sectorCode =='WIS' && overtimeCostTotal > 0">
           <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
          <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.overtimecalcostcheckap" ng-click="overtimeCostApCheckAll()">
             </th>
           <!--   <th class="width_5">JV Posting<input type="checkbox" ng-model="estimates.agentcostcheck">
             </th> -->
              <!-- <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'" >JV Posting<input type="checkbox" ng-model="estimates.overtimecalcostcheckap"></th> -->
             <th colspan=1 class="width_20 text-center" ng-click="toggleBlock('overtimeBlock')">Port</th>
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('overtimeBlock')">Overtime ({{overtimeCostTotal | number:2}})</th>
                
              <!--   <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('overtimeBlock')">Approved Estimate</th> -->
             <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('overtimeBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="overtimeBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.overtimeCostList" ng-controller="tableCtrl">
             <tr ng-if="row.bcAmount > 0">
             <td classs="width_5"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <td class="width_34">
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.port}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-6" ng-if="row.journalNo==null || row.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" ng-keyup="totalCal('','all')"  ng-disabled="isdisabled"/>
               </div>
               <div class="col-xs-6" ng-if="row.journalNo!=null && row.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmount}}</label>
               </div>
              </td>
              
               <td class="width_30">
             
               <div class="col-xs-6">
                <label class="col-md-1 control-label text-nowrap">{{row.bcAmountApproved}}</label>
               </div>
              </td>
              <td class="width_30">
               <div class="col-xs-8">
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
            </tbody>
           </table>
          </div>
               </div>
         <!-- End overtime charges -->
         <div class="table-responsive clear col-lg-9 div-center" ng-if = "audiCalCost > 0">
          <table class="table table-striped b-t b-light toggleBlock-currsor">
           <thead>
            <tr>
            <th class="width_5">Actual Posting<input type="checkbox" ng-model="estimates.audicalcostcheckap" /></th>
            <!--  <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.audicalcostcheck"></th> -->
             <th class="width_10 text-center"></th>
             <th colspan=1 class="width_30 text-center"  ng-click="toggleBlock('miscBlock')">Miscellaneous Cost Total ({{audiCalCost | number:2}})</th>
                          <th colspan=1 class="width_30 text-center" ng-click="toggleBlock('miscBlock')">Remarks</th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="miscBlock">
           <table class="table table-striped b-t b-light">
            <tbody>
             <!-- <tr>
              <td class="width_20">Miscellaneous Cost</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.miscCalCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.miscCalCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.miscCalCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.miscCalCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.miscApprovedDt}}</label>
			  </td>
             </tr>-->
             
             <tr ng-if="estimates.audiCalCost > 0">
              <td class="width_20">Audit Fee</td>
              <td class="width_30">
               <!--  <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div> -->
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.audiCalCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.audiCalCost}}</label>
               </div>
              </td>
<!--               <td class="width_20">Charter Remarks</td> -->
              <td class="width_30">
               <!-- <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div> -->
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.audiCalCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.audiCalCostRemarks}}</label>
               </div>
               <!-- <div class="col-xs-8">
                <label class="col-md-1 control-label text-nowrap">{{estimates.portSequence}} - {{estimates.port}}</label>
                <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
               </div> -->
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.audiApprovedDt}}</label>
			  </td>
			    <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
             </tr>
             
            <!--   <tr>
              <td class="width_20"> TERMINAL STEVE</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.termCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.termCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.termCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.termCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.termApprovedDt}}</label>
			  </td>
             </tr>
             
             
               <tr>
              <td class="width_20"> Tally</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.tallyCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.tallyCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.tallyCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.tallyApprovedDt}}</label>
			  </td>
             </tr>
             
             
              <tr>
              <td class="width_20"> Agency CRC</td>
              <td class="width_30">
                <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="estimates.charterHireCost" ng-keyup="totalCal('charter','')"/>
              </div>
               <div class="col-xs-6" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <input type="text" class="form-control input-sm" data-ng-model="estimates.agencymCost" ng-keyup="totalCal('','all')" ng-disabled="isdisabled" />
               </div>
               <div class="col-xs-6" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencymCost}}</label>
               </div>
              </td>
              <td class="width_20">Charter Remarks</td>
              <td class="width_30">
               <div class="col-xs-8">
               <textarea type="text" class="form-control input-sm" data-ng-model="estimates.charterRemarks"></textarea>
              </div>
               <div class="col-xs-10" ng-if="estimates.journalNo==null || estimates.journalNo==''">
                <textarea type="text" class="form-control input-sm" data-ng-model="estimates.agencyCostRemarks"></textarea>
               </div>
               <div class="col-xs-10" ng-if="estimates.journalNo!=null && estimates.journalNo!=''">
                <label class="col-md-1 control-label text-nowrap">{{estimates.agencyCostRemarks}}</label>
               </div>
              </td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{estimates.agencyApprovedDt}}</label>
			  </td>
             </tr> -->
            </tbody>
           </table>
          </div>
          </div>
        <!--  </div> -->
          <!--  
          <table class="table table-striped b-t b-light">
           <thead>
            <tr>             
             <th colspan=1 class="width_13 text-center">Insurance</th>        
             <th colspan=1 class="width_10 text-center">Insurance Cost Total ({{insuranceCostTotal | number:2}})</th>
             <th colspan=1 class="width_13 text-center">Remarks</th>
            </tr>
           </thead>
           <tbody ng-repeat="(trIndex, row) in estimates.insuranceCostList" ng-controller="tableCtrl">
            <tr>             
             <td class="width_30">
              <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="row.port" />
               <label class="col-md-1 control-label text-nowrap" >{{row.costType}}</label>
              </div>
             </td>
             <td class="width_30">
           <div class="col-xs-6">
               <input type="text" class="form-control input-sm" data-ng-model="row.bcAmount" readonly="readonly"/>
              </div>
             </td>
             <td class="width_30">
              <div class="col-xs-8">
              <label class="col-md-1 control-label text-nowrap" >{{row.otherRemarks}}</label>
               <textarea type="text" class="form-control input-sm" data-ng-model="row.otherRemarks"></textarea>
              </div>
             </td>
           
            </tr>
           </tbody>
          </table>
         -->
         </div>
		 

		<!-- REEFER ALLOCATION ALLOWANCE COST -->
		<!-- <div ng-if="reeferAllowanceCost > 0">
			<table
				class="table table-striped b-t b-light toggleBlock-currsor">
				<thead>
					<tr>
						<th class="width_10">Actual Posting <input
							type="checkbox" ng-model="estimates.reeferAllowancecostcheckap"  ng-disabled="estimates.jvNoReefAll"/></th>
						 <th class="width_5" ng-if="estimates.activity!='OWN OPERATING SHIPS'">JV Posting<input type="checkbox" ng-model="estimates.chartercostcheck"></th>
						<th class="width_10 text-center"></th>
						<th class="width_15" class="text-center"
							ng-click="toggleBlock('reeferAllowanceBlock')">Reefer Allocation Allowance Cost Total ({{reeferAllowanceCost | number:3}})</th>
						<th class="width_10" class="text-center"
							ng-click="toggleBlock('reeferAllowanceBlock')">Approved
							Estimate</th>
						<th class="width_20">Remarks</th>
						<th class="width_10">Approved Date</th>
						<th class="width_10">Approved JVPR No</th>
					</tr>
				</thead>
			</table>
			<div id="reeferAllowanceBlock">
				<table class="table table-striped b-t b-light">
					<tbody>
						<tr>
							<td class="width_10">Reefer Allocation Allowance Cost</td>
							<td class="width_15">
								<div class=col-xs-15>
									<label class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceCost}}</label>
								</div>
							</td>
							<td class="width_10">
								<div class="col-xs-15"
									ng-if="estimates.jvNoReefAll==null || estimates.jvNoReefAll==''">
									<label class="col-md-1 control-label text-nowrap">-</label>
								</div>
								<div class="col-xs-15"
									ng-if="estimates.jvNoReefAll!=null && estimates.jvNoReefAll!=''">
									<label class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceCostApproved}}</label>
								</div>
							</td>
							<td class="width_5">Reefer Allocation Allowance Remarks</td>
							<td class="width_5">
								<div class="col-xs-20">
									<label class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceRemarks}}</label>
								</div>
							</td>
							<td class="width_10"><label
								class="col-md-1 control-label text-nowrap">{{estimates.reeferAllowanceApprovedDt}}</label>
							</td>
							<td class="width_10"><span><a
									class="col-md-1 control-label" style="color: blue;"
									ng-click="printJournalVoucherDiv(estimates.jvNoReefAll)">
										<span class="tool-tip-span font-blue">{{estimates.jvNoReefAll}}</span>
								</a></span></td>
						</tr>
					</tbody>
				</table>
			</div>
		</div> -->
		 
         <div class="table-responsive clear col-lg-11 div-center">
          <table class="table table-striped b-t b-light toggleBlock-currsor" >
           <thead>
            <tr>
           <th class="width_5">Actual Posting<input type="checkbox" ng-model="otherAccountCheckAllAp" ng-click="otherCostApCheckAll()"></th>
            <!--  <th class="width_5">JV Posting<input type="checkbox" ng-model="otherAccountCheckAllJv" ng-click="otherCostJvCheckAll()"></th> -->
             <th class="width_1"></th>
             <th colspan=1 class="width_13 text-center" ng-click="toggleBlock('otherBlock')">Dr.Account<span style="color: red;">*</span></th>
             <th colspan=1 class="width_13 text-center" ng-click="toggleBlock('otherBlock')">Dr.Sub Account</th>
             <th colspan=1 class="width_13 text-center" ng-click="toggleBlock('otherBlock')">Cr.Account<span style="color: red;">*</span></th>
             <th colspan=1 class="width_13 text-center" ng-click="toggleBlock('otherBlock')">Cr.Sub Account</th>
             <th colspan=1 class=" width_8 text-center" ng-click="toggleBlock('otherBlock')">POL<span style="color: red;">*</span></th>
             <th colspan=1 class=" width_8 text-center" ng-click="toggleBlock('otherBlock')">POD</th>
             <th colspan=1 class="width_10 text-center" ng-click="toggleBlock('otherBlock')">Other Cost Total ({{otherCostTotal | number:2}})</th>
             <th colspan=1 class="width_13 text-center" ng-click="toggleBlock('otherBlock')">Other Remarks<span style="color: red;">*</span></th>
             <th class="width_15">Approved Date</th>
             <th class="width_15">Approved JVPR No</th>
            </tr>
           </thead>
          </table>
          <div id="otherBlock">
           <table class="table table-striped b-t b-light">
            <tbody ng-repeat="(trIndex, row) in estimates.otherCostList" ng-controller="tableCtrl">
             <tr>
              <td classs="width_5" style="padding-right: 7% !important;"><input type="checkbox" ng-model="row.otheraccountcheckap"></td>
              <!-- <td classs="width_5" style="padding-right: 7% !important;"><input type="checkbox" ng-model="row.otheraccountcheck"></td> -->
              <td class="width_13"><label class=" control-label text-left" >{{row.accountHeadName}}</label></td>
              <td class="width_13"><label class="col-md-1 control-label ">{{row.drSubAccountCode}}</label></td>
              <td class="width_13"><label class=" control-label text-left">{{row.crAccountHeadName}}</label></td>
              <td class="width_13"><label class="col-md-1 control-label ">{{row.crSubAccountCode}}</label></td>
              <td class="width_8"><label class=" control-label text-left text-nowrap">{{row.port}}</label></td>
              <td class="width_8"><label class=" control-label text-left text-nowrap">{{row.pod}}</label></td>
              <td class="width_10"><label class=" control-label text-left text-nowrap">{{row.bcAmount}}</label></td>
              <td class="width_13"><label class=" control-label text-left ">{{row.otherRemarks}}</label></td>
              <td class="width_15">
              	<label class="col-md-1 control-label text-nowrap">{{row.approvedDt}}</label>
              </td>
              <td class="width_15"><span><a
					class="col-md-1 control-label" style="color: blue;"
					ng-click="printJournalVoucherDiv(row.journalNo)"> <span
						class="tool-tip-span font-blue">{{row.journalNo}}</span>
				</a></span></td>
              <!-- <td>
                    <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                         validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                          <selectivity list="currencyList" ng-model="row.currency" property="row.currency" id="currency{{trIndex}}" object="currency"
                          validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" name="{{ 'Row' + $index + '(Currency)'}}" form-name = "lpoForm" ></selectivity>
                    </div>
                   </div>
                  </td>
                  <td> <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
                         name="exchangeRate{{trIndex}}"  ng-keyup ="calculateExchangeRateOnDtlTbl(row.exchangeRate,trIndex,row)"
                         validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">
                    </div>
                   </div>
                  </td> -->
              <!-- <td> <div class="row">
                       <div class="col-xs-12">
                         <input type="text" class="form-control input-sm" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                         ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
                         validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
                    </div>
                   </div>
                  </td> -->
              <!-- <td class="width_10">
              <div class="row">
               <div class="col-xs-12">
                <input type="text" class="form-control input-sm" id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}" readonly="readonly"
                 ng-keyup="amountCalculationBCTable(row.bcAmount,trIndex,row)" validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
                 friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
               </div>
              </div>
             </td>
             <td class="width_13">
              <div class="row">
               <div class="col-xs-12">
                <input type="text" class="form-control input-sm" id="otherRemarks{{trIndex}}" ng-model="row.otherRemarks" name="otherRemarks{{trIndex}}" readonly="readonly">
               </div>
              </div>
             </td> -->
             </tr>
            </tbody>
           </table>
           <!-- <div class="padding-right-5">
           <div class="col-md-4">
            <button ng-click="addRow(estimates.otherCostList)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
             <i class="fa fa-plus"></i>
            </button>
            <button ng-click="removeRow(estimates.otherCostList)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
             <i class="fa  fa-trash-o"></i>
            </button>
           </div>
          </div> -->
          </div>
         </div>
         <div class="padding-right-5 col-md-10 pull-right">
          <div class="form-group">
           <label class="col-md-4 control-label bold">Total</label>
           <div class="col-md-2">
            <input type="text" class="form-control input-sm text-right" data-ng-model="estimatesTotal" readonly="readonly" />
           </div>
          </div>
         </div>
        </div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12 text-center">
              <!-- <button ng-model="approve" class="btn btn-info"  
               class="btn btn-info" ng-click="excel()">
               <i class="fa fa-excel"></i>
                Jv Cost Excel Export
              </button>    -->
           <button ng-model="approve" class="btn btn-success" ng-if="operation=='approve'" class="btn btn-success" ng-click="openDatePopup('','approve')">
            <i class="fa fa-save"></i> Approve
           </button>
                          <!-- <button ng-model="approve" class="btn btn-success"  ng-if="estimates.activity!='OWN OPERATING SHIPS'"
               class="btn btn-success" ng-click="openDatePopup('Approve','jvpost')">
               <i class="fa fa-save"></i>
                JV Cost Account Posting
              </button>  -->
           <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
            <i class="fa fa-close"></i> Cancel
           </button>
          </div>
         </div>
        </div>
       </form>
      </div>
     </article>
    </div>
   </section>
  </div>
 </div>
</div>

 <script type="text/ng-template" id="estimateacctpostingThirdParty">  
 
<div class="wrapper-md">
  <div class="panel-body float-left padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date </legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;"> *</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="estimates.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
        
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="slotCostDtl">

<div class="modal-header bold"> Slot Cost Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
<div ng-if="slotCostDtlList.length == 0 || slotCostDtlObj.totalCost==0">

<span style="color:red;" class="bold">Slot cost details not found!. </span>

</div>
   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head" ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">

        <tr>
<th class="width_6">Quotation No.</th>
<th class="width_6">Customer</th>
<th class="width_6">Slot</th>
<th class="width_6" ng-if="slotCostDtlObj.m20>0">M20</th>
<th class="width_6" ng-if="slotCostDtlObj.m40>0">M40</th>
<th class="width_6" ng-if="slotCostDtlObj.m45>0">M45</th>
<th class="width_6" ng-if="slotCostDtlObj.d20>0">D20</th>
<th class="width_6" ng-if="slotCostDtlObj.d40>0">D40</th>
<th class="width_6" ng-if="slotCostDtlObj.d45>0">D45</th>
<th class="width_6" ng-if="slotCostDtlObj.r20>0">R20</th>
<th class="width_6" ng-if="slotCostDtlObj.r40>0">R40</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20>0">OOG20</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40>0">OOG40</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20>0">RI20</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40>0">RI40</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi20>0">FLEXI_20</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi40>0">FLEXI_40</th>
<th class="width_6" ng-if="slotCostDtlObj.im20>0">IMCO_20</th>
<th class="width_6" ng-if="slotCostDtlObj.im40>0">IMCO_40</th>
<th class="width_6" ng-if="slotCostDtlObj.oogSlotLoss>0">OOG Slot Loss</th>

<th class="width_6" ng-if="slotCostDtlObj.m20Rate>0">M20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m40Rate>0">M40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m45Rate>0">M45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d20Rate>0">D20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d40Rate>0">D40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d45Rate>0">D45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r20Rate>0">R20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r40Rate>0">R40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20Rate>0">OOG20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40Rate>0">OOG40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20Rate>0">RI20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40Rate>0">RI40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rev>0">Cost</th>
<th class="width_6" ng-if="slotCostDtlObj.rebate>0">Rebate</th>
<th class="width_6" ng-if="slotCostDtlObj.totalCost>0">Cost-Rebate</th>
           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack=='VERESK' " style="background-color:#98fb98 !important">
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>

     <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack!='VERESK' " >
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>
      

<tr ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">
         <td class="width_6 padding-text-align text-left " colspan="3" >          
            <span class="bold">Total</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0">
            <span class="bold">{{slotCostDtlObj.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span class="bold">{{slotCostDtlObj.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span class="bold">{{slotCostDtlObj.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span class="bold">{{slotCostDtlObj.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span class="bold">{{slotCostDtlObj.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span class="bold">{{slotCostDtlObj.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span class="bold">{{slotCostDtlObj.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span class="bold">{{slotCostDtlObj.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span class="bold">{{slotCostDtlObj.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span class="bold">{{slotCostDtlObj.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span class="bold">{{slotCostDtlObj.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span class="bold">{{slotCostDtlObj.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span class="bold">{{slotCostDtlObj.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span class="bold">{{slotCostDtlObj.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span class="bold">{{slotCostDtlObj.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span class="bold">{{slotCostDtlObj.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span class="bold">{{slotCostDtlObj.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span class="bold">{{slotCostDtlObj.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span class="bold">{{slotCostDtlObj.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span class="bold">{{slotCostDtlObj.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span class="bold">{{slotCostDtlObj.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span class="bold">{{slotCostDtlObj.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span class="bold">{{slotCostDtlObj.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span class="bold">{{slotCostDtlObj.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span class="bold">{{slotCostDtlObj.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span class="bold">{{slotCostDtlObj.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span class="bold">{{slotCostDtlObj.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span class="bold">{{slotCostDtlObj.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span class="bold">{{slotCostDtlObj.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtlObj.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right "  ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtlObj.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span class="bold">{{slotCostDtlObj.totalCost}}</span>            
         </td>
	
        </tr>
       </tbody>
 
    </table>
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#98fb98 !important"></span><span>
           * VERESK LOADING.</span>
<br>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>