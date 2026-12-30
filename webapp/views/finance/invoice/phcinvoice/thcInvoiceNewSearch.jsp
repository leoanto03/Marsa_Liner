<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 </div>
 <div class="panel body">
  <form class="form-horizontal" name="THCGenerateForm" role="form">
   <div class="row book-widget-row">
    <br />
    <div class="col-sm-12 col-md-5 ol-lg-4">
     <fieldset>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Vessel<span style="color: red;">*</span></label>
       <div class="col-md-6">
        <selectivity list="vesselList" property="thcGenerateData.vesselCode" id="vessel_code"></selectivity>
       </div>
      </div>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Voyage<span style="color: red;">*</span></label>
       <div class="col-md-6">
        <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity list="voyageList" property="thcGenerateData.voyage" id="voyage_id"></selectivity>
        </div>
       </div>
      </div>
      <div class="form-group form-group-label-left">
       <div class="row">
        <fieldset>
         <label class="col-md-5 control-label">POL</label>
         <div class="col-md-2" style="width: 19.66% !important" class="selectivity-input example-input selectivity-slot voyage_sel">
          <selectivity list="polList" property="thcGenerateData.pol" id="POL"></selectivity>
         </div>
         <label class="col-md-1 control-label">POD</label>
         <div class="col-md-2" style="width: 19.66% !important">
          <selectivity list="podList" property="thcGenerateData.pod" id="POD"></selectivity>
         </div>
        </fieldset>
       </div>
      </div>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Slot A/C</label>
       <div class="col-md-6">
        <div id="slot_select" class="selectivity-input example-input selectivity-slot slot_sel">
         <selectivity list="slotList" property="thcGenerateData.slot" id="mlo_short_name"></selectivity>
        </div>
       </div>
      </div>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Customer</label>
       <div class="col-md-6">
        <selectivity list="customerList" property="thcGenerateData.customer" id="mlo_short_name"></selectivity>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-5 ol-lg-4">
     <fieldset>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Company</label> <input type="text" ng-model="company" disabled="disabled"
        class="col-md-6 control-label text-left " />
      </div>
      <div class="form-group form-group-label-left">
       <label class="col-md-4 col-md-offset-1 control-label ">Service</label> <input type="text" ng-model="service" disabled="disabled"
        class="col-md-6 control-label text-left " />
      </div>
      <div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Activity</label>
							 <input type="text" ng-model="activity" disabled="disabled"
        class="col-md-6 control-label text-left " />
						</div>
     </fieldset>
    </div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <security:authorize access="hasRole('${form_code}_${view}')">
       <button class="btn btn-success" type="submit" ng-click="view(thcGenerateData)">Submit</button>
      </security:authorize>
      <button class="btn btn-info" type="button" ng-click="reset()">
       <i class="fa fa-undo"></i> Reset
      </button>
     </div>
    </div>
   </div>
   
   <div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<div
						class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
						<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
					</div>
					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1"></th>
										<th class="sorting width_10" st-sort="voyage">Voyage</th>
										<th class="sorting width_8" st-sort="customerName">Customer</th>
										<th class="sorting width_10" st-sort="payerName">Payer</th>
										<th class="sorting width_10" st-sort="pol">POL</th>
										<th class="sorting width_8" st-sort="pod">POD</th>
										<th class="sorting width_8" st-sort="blno">BL no</th>
										<th class="sorting width_8" st-sort="jakId">Jakarta Tariff ID</th>
										<th class="sorting width_8" st-sort="sailingDt">Sailing Date</th>
										<th class="sorting width_8" st-sort="status">Remarks</th>
										<th class="sorting width_8">Action</th>

									</tr>

								</thead>
								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="($index,objTranslationItem) in displayedCollection">
										<td class="width_1 text-center"><label
											class="i-checks m-b-none"> <input type="checkbox"
												name="selectedTypes[]" ng-model="objTranslationItem.check">
												<i></i>
										</label></td>
										<td class="width_6" ng-bind="objTranslationItem.voyage"></td>
										<td class="width_6" ng-bind="objTranslationItem.customerName"></td>
										<td class="width_6" ng-bind="objTranslationItem.payerName"></td>
										<td class="width_6" ng-bind="objTranslationItem.pol"></td>
										<td class="width_8" ng-bind="objTranslationItem.pod"></td>
										<td class="width_8" ng-bind="objTranslationItem.blno"></td>
										<td class="width_8" ng-bind="objTranslationItem.jakId"></td>
										<td class="width_8" ng-bind="objTranslationItem.sailingDt"></td>
										<td class="width_8" ng-bind="objTranslationItem.remarks"></td>
										<td class="width_8" ><button class="btn btn-primary" type="submit"  ng-click="generateTHC(objTranslationItem)">Generate THC</button></td>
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