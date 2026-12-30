<style>
.multiselect {
	width: 217px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div class="input-group">
										<select ng-model="mloshtname" multiple="multiple"
											id="mloshortname_id" name="mloshortname_id"
											ng-options="option.id as option.text for option in mloList"
											nextvalue=pol_id>
										</select>


									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Quotation</label>
								<div class="col-md-7">
									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot quotationNo">
										<input type="text"
											class="input-sm selectivity-single-select-input"
											nextvalue="poliso_id">
									</div>

								</div>
							</div>
 				<div class="form-group">
								<label class="col-md-5 control-label">SHIPMENT</label>
								<div class="col-md-7">

									<div class="input-group">
										<selectivity list="termsofshipmentList"
											property="quotation.termsofshipment" id="termsofshipment"
											ng-model="quotation.termsofshipment" nextvalue="Verified_id"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('termsofshipment','termsofshipment')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<div class="input-group">


										<select ng-model="pol" multiple="multiple" id="pol_id"
											name="pol_id"
											ng-options="option.id as option.text for option in port"
											nextvalue="pod_id">
										</select>


									</div>
								</div>
							</div>
						<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6">
									<div class="input-group">

										<select ng-model="pod" multiple="multiple" id="pod_id"
											name="pod_id"
											ng-options="option.id as option.text for option in port"
											nextvalue="quotationNo">
										</select>


									</div>
								</div>
							</div>
						<!-- 	<div class="form-group">
								<label class="col-md-5 control-label">VALID FROM </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">

										<input type="text" class="form-control input-sm   text-left"
											style="background: white" name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" placeholder='dd/mm/yyyy'
											nextvalue="validToDate" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div> -->
               <div class="form-group">
        <label class="col-md-5 control-label">VALID FROM</label>
        <div class="col-md-6">
       <ng-bs3-datepicker data-ng-model="quotation.validFrom" name="validFrom" id="validFromDate"  />
      <label class="control-label"   id=validFrom name="validFrom" >{{quotation.validFrom}}</label>
        </div>
       </div>    
  
					 

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL ISO CODE</label>
								<div class="col-md-6">
									<div class="input-group">
									
									<select ng-model="poliso" multiple="multiple" id="poliso_id"
											name="poliso_id"
											ng-options="option.id as option.text for option in portiso"
											nextvalue="podiso_id">
										</select>
										
 										<!-- <selectivity list="portiso" property="quotation.poliso"
											id="poliso_id" ng-model="quotation.poliso"
											nextvalue="podiso_id"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('poliso_id','poliso')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span> -->
									</div>
								</div>
							</div>
							

							<div class="form-group">
								<label class="col-md-5 control-label">POD ISO CODE</label>
								<div class="col-md-6">
									<div class="input-group">
									<select ng-model="podiso" multiple="multiple" id="podiso_id"
											name="podiso_id"
											ng-options="option.id as option.text for option in portiso"
											nextvalue="payer_id">
										</select>
										
 										<!-- <selectivity list="portiso" property="quotation.podiso"
											id="podiso_id" ng-model="quotation.podiso"
											nextvalue="payer_id"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('podiso_id','podiso')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span> -->
									</div>
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' nextvalue="validCreated" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div> -->
							
							 <div class="form-group">
        <label class="col-md-5 control-label">VALID TO</label>
        <div class="col-md-6">
       <ng-bs3-datepicker data-ng-model="quotation.validTo" name="validTo" id="validToDate"  />
      <label class="control-label"   id=validTo name="validTo" >{{quotation.validFrom}}</label>
        </div>
       </div>    

						</fieldset>
					</div>
				</div>
				<div class="row text-center">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" id="search" type="button"
									tooltip="Search" ng-click="search(quotation)">
									<i class="fa fa-search"></i>
								</button>
							</security:authorize>

								<button class="btn btn-success" type="button"
									ng-click="excelexport(quotation)" tooltip="bulkprint"> Excel Export
									 <a id="quotationExportnew" stype="display:none"
					href="filePath/QuotationReportnew.xls" download="QuotationReportnew.xls"></a>
								</button>
			<!-- 				
				<button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="quotationExport" href="filePath/Quotation Export.xls" download="Quotation Export.xls"></a>
       
					
					
       </button>  -->
      <!--  <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="quotationExport" stype="display:none"
					href="filePath/QuotationReport.xls" download="QuotationReport.xls"></a>
					
					
       </button>
 -->
							<button class="btn btn-info" type="reset" tooltip="Reset"
								ng-click="resetData()">
								<i class="fa fa-undo"></i>
							</button>
							<div class="excel"></div>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Quotation List</a></li>
			</ol>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_5" st-sort="quotationNo">Quot #</th>
							<th class="sorting width_10" st-sort="quotatondt">Quot Date</th>
							<th class="sorting width_12" st-sort="quotatonType">Quotaton
								Type</th>
							<th class="sorting width_18" st-sort="mloName">Customer</th>
							<th class="sorting width_5" st-sort="termsofshipment">Shipment</th>
							<th class="sorting width_5" st-sort="pol">POL</th>
							<th class="sorting width_5" st-sort="pod">POD</th>
							<th class="sorting width_20" st-sort="remarks">Remarks</th>
							<th class="sorting width_10" st-sort="validFrom">Valid From</th>
							<th class="sorting width_5" st-sort="validTill">Valid To</th>
							<th class="sorting width_5" st-sort="validTill">Status</th>
							<th class="width_30">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"
									ng-model="objTranslationItem.select"> <i></i>
							</label></td>
							<td><span tooltip="{{objTranslationItem.mloName}}"
								class="tool-tip-span">
								  <a href="#/quotratereqview/view/{{objTranslationItem.quotationNo}}" target="_blank"
										 ng-bind="objTranslationItem.quotationNo" class="col-md-6 text-left control-label"></a></span>
							</td>
							<td>{{objTranslationItem.quotatondt}}</td>
							<td><span tooltip="{{objTranslationItem.quotationType}}"
								class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
							</td>
							<td><span tooltip="{{objTranslationItem.mloName}}"
								class="tool-tip-span">{{objTranslationItem.mloName}}</span></td>

							<td>{{objTranslationItem.termsofshipment}}</td>
							<td><span tooltip="{{objTranslationItem.pol}}"
								class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
							<td><span tooltip="{{objTranslationItem.pod}}"
								class="tool-tip-span">{{objTranslationItem.pod}}</span></td>
							<td><span tooltip="{{objTranslationItem.remarks}}"
								class="tool-tip-span">{{objTranslationItem.remarks}}</span></td>
							<td>{{objTranslationItem.validFrom}}</td>
							<td>{{objTranslationItem.validTill}}</td>
							<td>{{objTranslationItem.status}}</td>

							<td class="td-actions text-center">
							 <security:authorize access="hasRole('${form_code}_${view}')">
        <span class="td-actions text-center" >
         <i class="fa fa-eye text-success-dker text" data-ng-click="view(objTranslationItem.quotationNo)" tooltip="Quotation View"></i>
           
        
      
        </security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
