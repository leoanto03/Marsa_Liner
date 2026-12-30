<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!-- <div class="panel-heading panel-heading-form font-bold">	
 <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a x-ui-sref="app.finance">Finance</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.invoice">Invoice</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.invoice.invoiceGenerate">Invoice Generate</a>
    </li>
   </ol> -->
 </div>
		<input type="hidden" value="${form_code}" id="form_code_id">
 <div class="panel body">
  <form class="form-horizontal" name="invoiceGenerateForm" role="form" ng-submit="invoiceGenerateForm(invoiceGenerateForm,invoiceGenerateData)" novalidate>
   <div class="row book-widget-row">
    <br />
<!--     <div class="col-sm-12 col-md-5 ol-lg-4"> -->
<!--      <fieldset> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Vessel</label> -->
<!--        <div class="col-md-6"> -->
<!--         <selectivity list="vesselList" property="invoiceGenerateData.vesselCode" id="vessel_code"></selectivity> -->
<!--        </div> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Voyage</label> -->
<!--        <div class="col-md-6"> -->
<!--         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel"> -->
<!--          <selectivity list="voyageList" property="invoiceGenerateData.voyageId" id="voyage_id"></selectivity> -->
<!--         </div> -->
<!--        </div> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <div class="row"> -->
<!--         <fieldset> -->
<!--          <label class="col-md-5 control-label">POL</label> -->
<!--          <div class="col-md-2" style="width: 19.66% !important" class="selectivity-input example-input selectivity-slot voyage_sel"> -->
<!--           <selectivity list="polList" property="invoiceGenerateData.pol" id="POL"></selectivity> -->
<!--          </div> -->
<!--          <label class="col-md-1 control-label">POD</label> -->
<!--          <div class="col-md-2" style="width: 19.66% !important"> -->
<!--           <selectivity list="podList" property="invoiceGenerateData.pod" id="POD"></selectivity> -->
<!--          </div> -->
<!--         </fieldset> -->
<!--        </div> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Slot A/C</label> -->
<!--        <div class="col-md-6"> -->
<!--         <div id="slot_select" class="selectivity-input example-input selectivity-slot slot_sel"> -->
<!--          <selectivity list="slotList" property="invoiceGenerateData.slot" id="mlo_short_name"></selectivity> -->
<!--         </div> -->
<!--        </div> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Customer</label> -->
<!--        <div class="col-md-6"> -->
<!--         <selectivity list="customerList" property="invoiceGenerateData.customer" id="mlo_short_name"></selectivity> -->
<!--        </div> -->
<!--       </div> -->
<!--      </fieldset> -->
<!--     </div> -->
<!--     <div class="col-sm-12 col-md-5 ol-lg-4"> -->
<!--      <fieldset> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Company</label> <input type="text" ng-model="company" disabled="disabled" -->
<!--         class="col-md-6 control-label text-left " /> -->
<!--        <label class="  control-label">{{company}} </label> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Service</label> <input type="text" ng-model="service" disabled="disabled" -->
<!--         class="col-md-6 control-label text-left " /> -->
<!--        <label class="  control-label">{{service}}</label> -->
<!--       </div> -->
<!--       <div class="form-group form-group-label-left"> -->
<!--        <label class="col-md-4 col-md-offset-1 control-label ">Activity</label> <input type="text" ng-model="activity" disabled="disabled" -->
<!--         class="col-md-6 control-label text-left " /> -->
<!--        <label class="  control-label">{{activity}}</label> -->
<!--       </div> -->
<!--      </fieldset> -->
<!--     </div> -->


<div class="panel-body">
			<form class="form-horizontal" name="loadingWOListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselist" property="vessel" name="vessel" id="vessel" 
										object="loadinglist.vessel" form-name = "loadingWOListForm"></selectivity>


								</div>
							</div>	
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="loadinglist.voyage" name="voyage" id="voyage"
										object="voyage" form-name = "loadingWOListForm"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="voyagePolList" id="pol"
										property="loadinglist.pol" name="pol" form-name = "loadingWOListForm"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					<br>
					<br>
					<br>
				</div>
				<center>
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${view }')">
								<button class="btn btn-success" type="button"
									data-ng-click="getLoadingSearchList(loadingWOListForm,loadinglist)">
									<i class="fa fa-search"></i>View
								</button>
								<button class="btn btn-danger" type="button"
									data-ng-click="reset()">
									<i class="fa fa-close"></i>Reset
								</button>
							</security:authorize>
						</div>
					</div>
				</center>
			</form>
		</div>


    <div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		
<div style="display: flex;justify-content: end;">
 <div class="col-md-4" align="left">
  <div class="input-group">
     <span class="input-group-btn">
      <button class="glyphicon glyphicon-search btn btn-sm btn-default" type="button"></button>
     </span>
     <input type="text" st-search="" class="input-sm form-control" placeholder="Search">
  </div>
 </div>	
 </div>	
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
				
						<tr>
							<th class="width_1"></th>
							
<!-- 							<th class="sorting width_6" st-sort="blno">BL No.</th> -->
<!-- 							<th class="sorting width_10" st-sort="voyageNo">Voyage</th> -->
<!-- 							<th class="sorting width_5" st-sort="pol">Pol</th> -->
<!-- 							<th class="sorting width_5" st-sort="pod">pod</th> -->
                            <!-- <th class="sorting width_10" st-sort="quotationNo"></th> -->
							<th class="sorting width_10" st-sort="quotationNo">Invoice No</th>
							<th class="sorting width_10" st-sort="voyage">Invoice Dt</th>
							<th class="sorting width_10" st-sort="pol">Voyage</th>
							<th class="sorting width_10" st-sort="sailingDate">MLO</th>
							<th class="sorting width_8" st-sort="mloName">POL</th>
							<th class="sorting width_8" st-sort="payerName">POD</th>
							<th class="sorting width_8" st-sort="exchangeRate">Sector</th>
							<th class="sorting width_8" st-sort="bcAmount">WO NO</th>
							<th class="sorting width_8" st-sort="bcAmount">Invoice Amt</th>
						</tr>

					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,objTranslationItem) in displayedCollection">

							<!-- <td class="width_1"></td> -->

							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes[]" ng-model="objTranslationItem.select">
									<i></i>
							</label></td>

						

<!-- 							<td class="width_6" ng-bind="objTranslationItem.blno"></td> -->
<!-- 							<td class="width_8" ng-bind="objTranslationItem.voyageNo"></td> -->
<!-- 							<td class="width_4" ng-bind="objTranslationItem.pol"></td> -->
<!-- 							<td class="width_4" ng-bind="objTranslationItem.pod"></td> -->
							
							<td class="width_10" ng-bind= "objTranslationItem.invoiceNo"></td>
							<!-- <td class="width_6" ng-bind="objTranslationItem.invoiceNo"></td> -->
							<td class="width_6" ng-bind="objTranslationItem.invoiceDt"></td>
							<td class="width_6" ng-bind="objTranslationItem.voyage"></td>
							<td class="width_6" ng-bind="objTranslationItem.mlo"></td>
							<td class="width_10" ng-bind="objTranslationItem.pol"></td>
							<td class="width_6" ng-bind="objTranslationItem.pod"></td>
							<td class="width_8" ng-bind="objTranslationItem.sector"></td>
                            <td class="width_8" ng-bind="objTranslationItem.workOrder"></td>
                            <td class="width_8" ng-bind="objTranslationItem.totaAmt | number:2"></td> 
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
<!--        <button class="btn btn-success" type="submit" ng-click="view(invoiceGenerateData)">Search</button> -->
       <!-- <button class="btn btn-success" type="submit" ng-click="Bulkview(invoiceGenerateData)">Bulk Mail</button> -->
<!--       <button class="btn btn-info" type="button" ng-click="reset()"> -->
<!--        <i class="fa fa-undo"></i> Reset -->
<!--       </button> -->
      <button class="btn btn-success" type="submit" ng-click="generateInvoice()">Generate Invoice</button>
     </div>
    </div>
   </div>
   
   
  </form>
 </div>
</div>
</div>