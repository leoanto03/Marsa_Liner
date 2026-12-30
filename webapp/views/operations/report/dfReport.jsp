<style>
.ngdialog-content{
width:100% !important
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
<!--  <div class="panel panel-default panel-default-form"> -->
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="transhipmentSummaryForm" role="form"  
   ng-submit= "gettranshipmentSummaryReport(transhipmentSummaryForm,transhipmentSummary)" novalidate>
   
    
    <div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Vessel</label>
									<div class="col-md-8">
										<selectivity list="vesselList" property="transhipmentSummary.vesselName" name="vessel"
											object="transhipmentSummary.vesselName"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POL</label>
									<div class="col-md-8">
									
									<select ng-model="transhipmentSummary.poll" multiple="multiple"
              							id="pol"  name="pol" ng-options="option for option in polList"
              						></select>
										<!-- <selectivity list="voyagePolList"
											property="finalloadingSummarylist.pol" name="pol"></selectivity> -->
									</div>
								</div>
								<!-- <div class="form-group">
									<label class="col-md-4 control-label">Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="slotList"
											property="transhipmentSummary.slot" name="slot"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Sub Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="subslotList"
											property="transhipmentSummary.subslot" name="subslot"></selectivity>
									</div>
								</div>	 -->							

								<div class="form-group">
									<label class="col-md-4 control-label">Customer</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->
											<select ng-model="transhipmentSummary.mloshtname" multiple="multiple"
												id="mloshortname_id" name="mloshortname_id"
												ng-options="option.id as option.text for option in mloList"
												nextvalue=pol_id>
											</select>
										<!-- </div> -->
									</div>
								</div>


<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Service</label> -->
<!-- 									<div class="col-md-8"> -->
<!-- 										<label class="control-label">{{transhipmentSummary.service}}</label> -->
<!-- 									</div> -->
<!-- 								</div> -->
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Activity</label> -->
<!-- 									<div class="col-md-8"> -->
<!-- 										<label class="control-label">{{transhipmentSummary.activity}}</label> -->
<!-- 									</div> -->
<!-- 								</div> -->
							</fieldset>
						</div>


						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Voyage</label>
									<div class="col-md-8">
										<selectivity list="voyageList"
											property="transhipmentSummary.voyageNo" name="voyage"
											object="voyage"></selectivity>
									</div>

								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POD</label>
									<div class="col-md-8">
										<!-- <selectivity list="voyagePodList"
											property="finalloadingSummarylist.pod" name="pod"></selectivity> -->
											<select ng-model="transhipmentSummary.podl" multiple="multiple"
              							id="pod"  name="pod" ng-options="option for option in polList"
              						></select>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">FPOD</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->

											<select ng-model="transhipmentSummary.fpd" multiple="multiple" id="fpod_id"
												name="fpod_id"
												ng-options="option for option in potList"
												>
											</select>

										<!-- </div> -->
									</div>
								</div>


								<!-- <div class="form-group">
									<label class="col-md-4 control-label">Stack</label>
									<div class="col-md-8">
										<selectivity list="stackList"
											property="transhipmentSummary.stack" name="stack"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Company Location</label>
									<div class="col-md-8">
										<label class="control-label">{{transhipmentSummary.companyLocation}}</label>
									</div>
								</div> -->
								
							</fieldset>
						</div>

					</div>
					
					
				</div>
				<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${view}')">
									<button class="btn btn-success"
										ng-click="getDFReportList()">
										<i class="fa fa-search"></i>View Report
									</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
									<button class="btn btn-primary" ng-click="exportExcel()">
									<a		id="GLExport1" stype="display:none"
											href="filePath/DFReport.xls"
											download="DFReport.xls"></a>
										<i class="fa fa-download"> </i>Export Excel
									</button>
									
									</security:authorize>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
				
    

<br>
						<div class="row">
							<div class="col-xs-12">


								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection" st-safe-src="rowCollection">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<th class="sorting width_5" st-sort="week">VESSEL</th>
														<th class="sorting width_10" st-sort="voyage">VOYAGE</th>
														<th class="sorting width_5" st-sort="pol">BL NO</th>
														<th class="sorting width_5" st-sort="pod">LOADING NO</th>
														<th class="sorting width_15" st-sort="sectorName">SECTOR</th>
														<th class="sorting width_10" st-sort="sailingDate">POL</th>
														<th class="sorting width_10" st-sort="thirdPartyOrSsf">POD</th>
														<th class="sorting width_15" st-sort="activityType">FPOD</th>
														<th class="sorting width_10" st-sort="vesselOperator">CUSTOMER</th>
														<th class="sorting width_10" st-sort="vesselOperator">TEUS</th>
														<th class="sorting width_10" st-sort="vesselOperator">WEIGHT</th>
														<th class="sorting width_10" st-sort="vesselOperator">SPECIAL</th>
														<th class="sorting width_10" st-sort="vesselOperator">BILLING TERMS</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="sailingsReport in displayedCollection">

														<td>{{sailingsReport.vesselName}}</td>
														<td>{{sailingsReport.voyageNo}}</td>
														<td>{{sailingsReport.blNO}}</td>
														<td>{{sailingsReport.loadingId}}</td>
														<td>{{sailingsReport.sectorId}}</td>
														<td>{{sailingsReport.pol}}</td>
														<td>{{sailingsReport.pod}}</td>
														<td>{{sailingsReport.fpod}}</td>
														<td>{{sailingsReport.customer}}</td>
														<td>{{sailingsReport.no_of_teus}}</td>
														<td>{{sailingsReport.total_weight}}</td>
														<td>{{sailingsReport.special}}</td>
														<td>{{sailingsReport.billing_terms}}</td>

													</tr>
												</tbody>
											</table>
										</div>
										<footer class="panel-footer panel-footer-list">
											 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>   
  
  
            
   
   
   </form>
  </div>
 </div>
</div>
<script type="text/ng-template" id="bookingsummary">

<div class="modal-header"> T/S Details </div>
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
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in lBookingSummary" ng-init="$rowIndex = $index" ng-if="lBookingSummary.length > 0">
		      <tr ng-if="$rowIndex == 0" style="background-color:#99d8d0" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		      <tr ng-if="$rowIndex == 1" style="background-color:#33CCCC">
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
			  <tr ng-if="$rowIndex == 2" style="background-color:#FFA500">
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
			  <tr ng-if="$rowIndex == 3" style="background-color:#f0c5f8" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lBookingSummary.length < 0">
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
 <!-- <button class="btn btn-info" type="button" ng-click="okconfirm()">OK</button>  <tr ng-if="lBookingSummary[$index].pol != lBookingSummary[$index+1].pol || lBookingSummary[$index].pod != lBookingSummary[$index+1].pod ">
		
		       <th class="width_6 th-total" colspan="8" style="color: red"><span class="tool-tip-span">Total for
		         {{lBookingSummary[$index].pol}} to {{lBookingSummary[$index].pod}}</span></th>
				<th class="width_6 text-center th-total" style="color: red"  data-ng-repeat ="column in bookingHeaderList" ng-if="$index>9"
		          data-ng-class={hide:(!column.visible)}>
		             <span ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{lBookingSummary|sumByST:column.id:bookingSummary.pol:bookingSummary.pod}}</span>
		          <span ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
		          </th>
		      </tr> 
  <tfoot ng-if="lBookingSummary.length > 0">
		      <tr>
		       <th colspan="8" class="th-total" style="color: #0f766e">Grand Total</th>
		       <th class="width_6 text-center th-total" style="color: #0f766e"   data-ng-repeat ="column in bookingHeaderList" ng-if="$index>9"
		          data-ng-class={hide:(!column.visible)}>
		          <span ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{lBookingSummary|sumGrand:column.id}}</span>
		          <span ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
		          </th>
		      </tr>
		    </tfoot> -->