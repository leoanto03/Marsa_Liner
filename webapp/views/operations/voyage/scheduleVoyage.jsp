<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.ngdialog-content{
	width: 50%;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet" type="text/css">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operations</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.voyage">Voyage</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.voyage.scheduleVoyage">Schedule Voyage</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.voyage.scheduleVoyage-add">Add</a>
    </li>
   </ol>
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="bookingRequestForm" role="form" ng-submit="saveVoyage();" novalidate>
    <div class="row book-widget-row">
     <marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();" scrolldelay="125">
		Latest Changes:- 
		a) On change of portstay/speed the subsequent ports will be calculated automatically.
		b) Berthing/out changes will be affected on click of save/calculate button.
		c) Distance is mandatory.
		</marquee>
    <div class="col-sm-12 col-md-4 col-lg-4">
     <div class="form-group">
            <label class="col-md-5 control-label  vessel-text" ng-if="actionFlag != 'V'">Vessel</label>
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="actionFlag === 'V'">Vessel</label>
            <div class="col-md-6" ng-if="actionFlag != 'V' && actionFlag != 'E'">
	           <selectivity  list="vesselList" property="vesselHeader.vesselCode" id="vessel_id" object="vesselObj"></selectivity>
            </div>
            <div class="col-md-6" ng-if="actionFlag === 'E'">
	            <input type="text" readOnly="readonly" data-ng-model="vesselHeader.vesselName" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
			<div class="col-md-6" ng-if="actionFlag === 'V'">
	            <label class="control-label">{{vesselHeader.vesselName}}</label>
            </div>
           </div>
    </div>
    
    <div class="col-sm-12 col-md-4 col-lg-4">
     <div class="form-group">
            <label class="col-md-3 control-label  vessel-text" ng-if="actionFlag != 'V'">Service</label>
            <label class="col-md-3 control-label  vessel-text font-bold" ng-if="actionFlag === 'V'">Service</label>
            <div class="col-md-6" ng-if="actionFlag != 'V' && actionFlag !='E'">
	           <selectivity  list="serviceList" property="vesselHeader.serviceCode" id="service_id"></selectivity>
            </div>
             <div class="col-md-6" ng-if="actionFlag === 'E'">
	            <input type="text" readOnly="readonly" data-ng-model="vesselHeader.serviceCode" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
			<div class="col-md-6" ng-if="actionFlag === 'V'">
	            <label class="control-label">{{vesselHeader.serviceCode}}</label>
            </div>
           </div>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
           <div class="form-group">
            <label class="col-md-3 control-label" ng-if="actionFlag != 'V'">Remarks</label>
            <label class="col-md-3 control-label font-bold" ng-if="actionFlag === 'V'">Remarks</label>
            <div class="col-md-5">
				<textarea class="remark" data-ng-model="vesselHeader.remarks" rows="2" cols="20" name="remark"></textarea>
				</div>
				</div>
      </div>
      </div>
      <div class="col-md-5"
										style="font-size: 14px; padding: 0; color: red;">
										<span
											style="width: 15px; height: 15px; float: left; background: #F39D9D !important;"></span>&nbsp;<span>
											 Any changes made in <span style="color: #F39D9D">Wewak</span> -coloured rows will not be saved.</span><br> 



									</div>
 <!--    handsontable -->
  <!--   <div class="well book-widget-well"> -->
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
<!--       <button name="load">Load</button>
          <button name="save">Save</button>
          <label><input type="checkbox" name="autosave" checked="checked" autocomplete="off"> Autosave</label>  -->
         <div style="overflow: inherit; height: auto; width: 100%">
         <div id="dateTimepicker" style="display:none">
         </div>
       <div id="scheduleVoyage" style="min-height:300px;overflow:scroll;" class="scheduleVoyage"></div>
      </div>
     </div>
     </div>
     <div class="row">
      <div class="col-sm-6 col-md-6 col-lg-6">
       <button class="btn btn-primary btn-sm " type="button" id="add_row" data-ng-click="addRow('S');" style="margin-top: 9px;">
        <i class="fa fa-plus"></i>
        Break Voyage
       </button>
       <button class="btn btn-danger btn-sm " type="button" id="add_row" data-ng-click="deletePendingVoyage();" style="margin-top: 9px;" >
        <i class="fa fa-close"></i>
        Delete Pending Voyage(s)
       </button>
       <button class="btn btn-primary btn-sm " type="button" id="add_row" data-ng-click="addRow('P');" style="margin-top: 9px;" >
        <i class="fa fa-plus"></i>
        Break as Plan Voyage
       </button>
         <button class="btn btn-primary btn-sm" type="button" id="add_row" data-ng-click="calculation(false);"  ng-if="vesselHeader.serviceCode=='CCG SERVICE'" style="margin-top: 9px; background-color: #2E958B; border-color: #2E958B;">
        <i class="fa fa-calculator"></i>
        Calculate
       </button>
      </div>
     <!--  <div class="col-sm-3 col-lg-3 col-md-offset-1" style="margin-top: 9px; width: 140px; margin-left: 155px;">
       <label>TOTAL TUES</label>
      </div>
      <div class="col-sm " id="totals" style="margin-top: 9px;">
       <input type="text" class="form-control input-sm" id="totals" ng-model="totals" readonly style="width: 88px;">
       <input type="hidden" id="weight" ng-model="weight" readonly style="width: 88px;">
      </div> -->
     </div>
   <!--  </div> -->
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      <%--  <security:authorize access="hasRole('${form_code}_${add}')"> --%>
       <button class="btn btn-success" id="save" type="submit" ng-click="validated=true"  type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <%-- </security:authorize> --%>
        <%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
        <button class="btn btn-primary " id="excel_export" ng-click="exportData();"  type="button">
        <i class="fa fa-save"></i>
        Export Excel
       </button>
       <%-- </security:authorize> --%>
        <%-- <security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
      <!--  <button class="btn btn-info" id="send_mail"  ng-click="sendMail();"  type="button">
        <i class="fa fa-envelope"></i>
        Publish & Send Mail
       </button> -->
       
        <button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" id="send_mail"  ng-click="sendMail();"  type="button">
        <i class="fa fa-envelope"></i>
        Publish & Send Mail
       </button>
       
    <!--      <button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" ng-click="sendEDI();"  type="button">
        <i class="fa"></i>
        GENERATE MOL EDI
       </button>  -->
       <!--  <button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" ng-click="sendYMLEDI();"  type="button">
        <i class="fa"></i>
        GENERATE YML EDI
       </button>  
        -->
       <%-- </security:authorize> --%>
        <%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
       <button class="btn btn-success  approve-btn"  ng-click="approve();"  type="button">
        <i class="fa fa-check"></i>
        Approve
       </button>
       <%-- </security:authorize> --%>
            <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/scheduleVoyage.xls" download="scheduleVoyage.xls"></a>
            
            <a id="ediExport" stype="display:none" href="assets/edi/VesselScheduleEdi.txt" download="VesselScheduleEdi.txt"></a>
            <a id="ediYMLExport" style="display:none"  href="" download=""></a>
       <button class="btn btn-danger " type="button" id="cancel" ng-model="cancel" ng-click="cancel();">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      <%-- 
       <button class="btn btn-danger " type="button" id="cancel" ng-model="cancel" ng-click="MAIL();">
        <i class="fa fa-close"></i>
        MAIL
       </button> --%>
       
      </div>
     </div>
    </div>

   </form>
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
 </div>
 	<div class="row">
	 	<div class="col-sm-12 col-md-12 col-lg-12">
	        <span class ="padding-left-10">
		 		<a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>	         	
	        </span>
	       </div>
	</div> 	
</div>

<script type="text/ng-template" id="myModalContent">
<div class="modal-header mail-header h4">Send Mail To The Customer</div>
	<div class="col-md-12 m-t-sm">
<div class="col-xs-4">
			<label class="col-md-5 control-label">Vessel</label>
			<div class="col-md-7 padding-bottom-10">
				<label    class="control-label">{{vesselHeader.vesselCode}}</label>

			</div>
</div>
<div class="col-xs-4">
			<label class="col-md-5 control-label">Service</label>
			<div class="col-md-7 padding-bottom-10">
				<label   class="control-label">{{vesselHeader.serviceCode}}</label>
			</div>
</div>

<div class="col-xs-4" ng-if="employeeList.length && employeeList[0].typeofMails == 'country'">
    <label class="col-md-5 control-label">Country</label>
    <div class="col-md-7 padding-bottom-10">
       <select class="form-control input-sm"
        ng-model="mailData.selectedCountry"
         ng-options="c.id as c.text for c in countryList">
    <option value="">Select Country</option>
</select>
    </div>
</div>
	</div>
<div class="panel panel-default panel-default-list"
     st-table="displayedCollection"
     st-safe-src="employeeList">

		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox"
                           ng-model="selectAll"
                           ng-change="toggleSelectAll(selectAll)"> <i></i>
							</label></th>
            				<th class="width_30 text-center">Email Id</th>
							<th class="width_30 text-center">Country</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
          <tr ng-repeat="objEmployeeList in filteredEmployees = (displayedCollection | filter:countryFilter) track by $index">
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="objEmployeeList.checked"  ng-change="onRowSelectionChange()" class="bulk-delete">
              <i></i>
             </label>
            </td>
            <td class="width_30 text-center">
            	<input type="text" ng-model="objEmployeeList.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
 
            </td>

<td class="width_30 text-center">
    <span class="text-info font-bold">
        {{getCountryName(objEmployeeList.countryCode)}}
    </span>
</td>

           </tr>

<tr ng-if="filteredEmployees.length == 0">
    <td colspan="3" class="text-center text-danger">
        No Result Found
    </td>
</tr>
            </tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
<div class="modal-footer">
	<button class="btn btn-success m-t-sm" ng-click="mailConform(objEmployeeList)">OK</button>
	<button class="btn btn-danger m-t-sm" ng-click="closeThisDialog()">Cancel</button>
</div>
	</div>

 </script>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Schedule Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Schedule Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Schedule_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 
<script type="text/ng-template" id="deletePendVoy">
<div class="modal-header"> Please Select Pending Voyages to delete: </div>
<div class="row">
<div class="width_90 m-n-auto">
      <div class="col-sm-12 col-md-3 col-lg-3" ng-repeat="penVoy in pendingVoyages">
          <label><input type="checkbox" name="autosave" ng-model="penVoy.select" ng-change="checkUncheck($index, penVoy.select);"> &nbsp;{{vesselCode}}{{penVoy.voyageId}}</label>  
      </div>
 </div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
	<button class="btn btn-danger" ng-click="delPendingVoyages()">Delete</button>
</div>
</script> 