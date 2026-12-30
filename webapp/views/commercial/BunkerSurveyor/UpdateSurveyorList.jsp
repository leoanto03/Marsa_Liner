
<style>
.ngdialog-content{
width:100% !important
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Commercial</a></li>
				<li><a>Bunker Surveyor</a></li>
					<li><a>Update Surveyor List</a></li>
		
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsreportForm" class="form-horizontal" novalidate>
			 <div class="row book-widget-row">
    <div class="col-sm-12 col-md-4 col-lg-4">
     <fieldset>
      <div class="form-group">
       <label class="col-md-5 control-label">Supplier </label>
		       <div class="col-md-6 inputGroupContainer">
				      <selectivity  list="surveyorList1" property="bunker.surveyor" id="surveyor" name="surveyor"
       ng-model="bunker.surveyor" validation="required" friendly-name="Surveyor"  form-name="TenderCalenderForm" ></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel</label>
							<div class="col-md-7">
							         <selectivity  list="vesselList"  name ="vessel" property="bunker.vessel" id="vessel"
          ng-model="bunker.vessel"  validation="required" friendly-name="Vessel" form-name="TenderCalenderForm" ></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity  list="voyageList" property="bunker.voyage" id="voyage" name ="voyage"
            ng-model="bunker.voyage"    validation="required" friendly-name="Voyage" form-name="TenderCalenderForm"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
   <div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Port</label>
							<div class="col-md-6 inputGroupContainer">
								     <selectivity  list="polList" property="bunker.port" ng-model="bunker.port" id="port"  name="port"
      validation="required" friendly-name="Port" form-name="TenderCalenderForm" ></selectivity>
							</div>
						</div>
					</fieldset>
				</div>


			</div>
 
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<!--    <button class="btn btn-success" type="button" ng-click="getData()">
           <i class="fa fa-save"></i>
           Submit
          </button> -->
          
           <button class="btn btn-success" type="button" ng-click="getList()">
        <i class="fa fa-search"></i>
        Search
       </button>
								<!-- 		<button class="btn btn-info" type="button" ng-click="reset()">
											<i class="fa fa-close"></i> Reset
										</button> -->
									  
      <!--   <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="containerExport" stype="display:none"
					href="filePath/BunkerPlattReport.xls" download="BunkerPlattReport.xls"></a>
					
					
       </button>
					 -->		
		
									<!-- 	<button class="btn btn-primary"
											data-ng-click="pendingAssign(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> PENDING ALLOCATION LOADINGS
										</button>
										
										<button class="btn btn-primary"
											data-ng-click="Mismatching(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> TRANSHIPMENT FREIGHT TRANSFER A/C -MIS MATCHING
										</button> -->
										
										<div class="excel"></div>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				
	<%-- 			     <div class="table-responsive">
  <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr ng-if="summaryReportList.length > 0">
      <th></th>
         <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
         </tr>
     </thead>
     
     <tbody ng-repeat="reportObj in summaryReportList" ng-init="$rowIndex = $index" ng-if="summaryReportList.length > 0">
      <tr>
      <td>	<button ng-click="findbooking(reportObj.trasdtlId,reportObj.bookdtlid)" 
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Booking" ng-disabled="disabled">
									<i class="fa fa-list-alt"></i>
									</button></td>
       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="($index >= 1 && $index!=5)|| (($index<1 || $index==5)  && (summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol|| summaryReportList[$rowIndex].fpod != summaryReportList[$rowIndex-1].fpod))">{{reportObj[column.id]}}</span>
        </td>
      </tr>
    
     </tbody>
    
    </table>
    </div>  --%>
			  <div class="panel-body float-left padding-0" st-table="summaryReportList" st-safe-src="rowCollection"  style="width:100%">

   <div class="table-responsive ">
     <table  class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" >
 
      <thead class="dataTables-Main-Head">
      <tr>
      
         <!-- <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
        -->
      <th class="width_5 text-center" st-sort="customId">Bunker Confirmation No</th>
      <th class="width_5 text-center" st-sort="customId">Vessel</th>
         <th class="width_5 text-center" st-sort="custname">Voyage</th>
                 <th class="width_5 text-center" st-sort="meetCallDate">Supply Date</th>
        
                 <th class="width_5 text-center" st-sort="referral">Supplier</th>
                 <th class="width_5 text-center" st-sort="nextFollowUpDate">Port</th>
               
                 <th class="width_5 text-center">Action</th>
                  
                </tr>
      </thead>
	  
	  <tbody class="dataTables-Main-Body">
     
	    <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"ng-init="$rowIndex = $index" ng-repeat="reportObj in summaryReportList" >
	      
				<%-- 					<td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="($index >= 1 && $index!=5)|| (($index<1 || $index==5)  && (summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol|| summaryReportList[$rowIndex].fpod != summaryReportList[$rowIndex-1].fpod))">{{reportObj[column.id]}}</span>
        </td> --%>
									
				
	     	         <td class="width_10  text-center">{{reportObj.bunkerconfNumber}}</td>
	         <td class="width_20  text-center">{{reportObj.vessel}}</td>
	     <td class="width_20  text-center">{{reportObj.voyage}}</td>
                 <td class="width_20  text-center">{{reportObj.supplyDate}}</td>
           <td class="width_20  text-center">{{reportObj.surveyor}}</td>
                
                <!--  <td class="width_20  text-center">{{customComm.scontainerno}}</td> -->
                 <td class="width_20  text-center">{{reportObj.port}}</td>
              	<td class=" td-actions text-center" >
												<span> <i 
												
												class="fa fa-close text-danger-dker text"
									data-ng-click="saveRemarks(reportObj)"></i>
								                </span>
												</td>
           
                </tr>
        
      </tbody>
     </table>
    </div> 
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div> 
			</form>
		</div>
		 
	</div>
</div>
<script type="text/ng-template" id="reportObj">

<div class="modal-header"> Booking Summary Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="reportObj in lreportObj" ng-init="$rowIndex = $index" ng-if="lreportObj.length > 0">
		      <tr>
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{reportObj[column.id]}}</span>
		          
		          </td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="reportObj in lreportObj" ng-if="lreportObj.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>