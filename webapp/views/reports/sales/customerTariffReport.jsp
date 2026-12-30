<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb padding-left-0">
				<li><a>Pricing </a></li>
				<li><a>Reports</a></li>
				<li>Customer Tariff Report</li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<input type="hidden" value="${form_code}" id="form_code_id">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mlomaster"
										property="freightReport.mloshtname" id="mlo_id"
										ng-model="freightReport.mloshtname" name="mlo_id"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					 <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL ISO</label>
                          <div class="col-md-7">
                          <select id="poliso_id" multiple="multiple" name="polIso"
										ng-model="freightReport.lpoliso"
										ng-options="option.id for option in portpolIsoList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portpolIsoList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.poliso}}"></option>
									</select>
                         </div>
                        </div>
                        </div>
                         <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POD ISO</label>
                          <div class="col-md-7">
                          <select id="podiso_id" multiple="multiple" name="podIso"
										ng-model="freightReport.lpodiso"
										ng-options="option.id for option in portpodIsoList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portpodIsoList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.podiso}}"></option>
									</select>
                         </div>
                        </div>
                        </div>
                        
<!-- 					<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 						<fieldset> -->
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">POL ISO</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="portIsoList" property="freightReport.poliso" -->
<!-- 										id="poliso_id" ng-model="freightReport.poliso" -->
<!-- 										name="poliso_id"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->
<!-- 						</fieldset> -->
<!-- 					</div> -->
<!-- 					<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 						<fieldset> -->
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">FPOD ISO</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="portIsoList" property="freightReport.podiso" -->
<!-- 										id=podiso_id " ng-model="freightReport.podiso" -->
<!-- 										name="podiso_id"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->
<!-- 						</fieldset> -->
<!-- 					</div> -->
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									From </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="freightReport.frmDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>
					 <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL</label>
                          <div class="col-md-7">
                          <select id="pol" multiple="multiple" name="pol"
										ng-model="freightReport.lpol"
										ng-options="option.id for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.pol}}"></option>
									</select>
                         </div>
                        </div>
                        </div>
<!-- 					<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 						<fieldset> -->
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">POL</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="port" property="freightReport.pol" -->
<!-- 										id="pol_id" ng-model="freightReport.pol" name="pol_id"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->
<!-- 						</fieldset> -->
<!-- 					</div> -->

<!-- 					<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 						<fieldset> -->
<!-- 							<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">FPOD</label> -->
<!-- 								<div class="col-md-7"> -->
<!-- 									<selectivity list="portFpod" property="freightReport.pod" -->
<!-- 										id=pod_id " ng-model="freightReport.pol" name="pod_id"></selectivity> -->
<!-- 								</div> -->
<!-- 							</div> -->
<!-- 						</fieldset> -->
<!-- 					</div> -->

					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POD</label>
							<div class="col-md-7">
								<select id="fpod" multiple="multiple" name="fpod"
										ng-model="freightReport.lfpod"
										ng-options="option.id for option in fpodList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in fpodList"
											value="{{getfpodId(option)}}"
											data-ng-bind-template="{{option.pod}}"></option>
									</select>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									To</label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="freightReport.toDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">Sector</label>
                          <div class="col-md-7">
                           <select id="sectorid" multiple="multiple" name="sector"
										ng-model="freightReport.lsector"
										ng-options="option.id for option in sectorList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in sectorList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.sector}}"></option>
									</select> 
<!-- 									<selectivity list="sectorList" property="freightReport.sector" -->
<!-- 										id="sectorid" name="sector" ng-model="freightReport.sector" friendly-name="Sector" ></selectivity> -->
                         </div>
                        </div>
                        </div>
                        
				</div>
				<div ng-if="messageHeaderList.length > 0">
					<div>
						<header id="btntoggle" data-role="heading"
							class="btn btn-default col-sm-12 col-md-12 col-lg-12"
							data-ng-click="isCollapsed = !isCollapsed">
							<div class="row">
								<a>Report Header</a>
							</div>
						</header>
						<div data-role="content" class="form-horizontal"
							data-collapse="isCollapsed">
							<ul class="dragList row list-unstyled">
								<li data-ng-repeat="column in messageHeaderList"
									class="col-sm-3 col-md-3 col-lg-3">
									<div class="row" data-ng-drag="column.isDraggable"
										data-ng-drop="column.isDraggable"
										data-ng-drop-success="onDropComplete($index, $data,$event)"
										data-ng-drag-data="column" style="width: 100%">
										<label class="control-label col-md-8">{{column.title}}
											:</label>
										<div class="col-md-4">
											<label class="i-checks m-b-none checkbox"> <input
												type="checkbox" data-ng-click="getSelectedColumn(column)"
												data-ng-model="column.visible"
												data-ng-disabled="column.isDefault" /> <i></i>
											</label>
										</div>
									</div>
								</li>
								<li class="col-md-3 col-sm-3 col-lg-3 last-child"
									data-ng-drop="true"
									data-ng-drop-success="onDropComplete($index, $data,$event)">
									<div class="row">
										<div class="col-md-4">
											<label class="i-checks m-b-none checkbox"> </label>
										</div>
									</div>
								</li>
							</ul>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button" tooltip="Search"
									ng-click="search(freightReport)">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>

							<button class="btn btn-info" type="button"
								class="btn btn-success" tooltip="Reset" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									class="btn btn-success" ng-click="exportData()">
									<i class="fa fa-export"></i> Export Excel
								</button>
								<button class="btn btn-primary" type="button"
									class="btn btn-success" ng-click="exportPdfData()">
									<i class="fa fa-export"></i> Export PDF
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${send_mail}')">
								<button class="btn btn-success" type="button"
									ng-click="SendCustTariff(freightReport)" tooltip="Send Mail">
									<i class="fa fa-upload"></i> Send Mail
								</button>
								<button class="btn btn-success" type="button"
									ng-click="CustTariffTermstemplate(freightReport)"
									tooltip="Terms">
									<i class="fa fa-upload"></i> Terms
								</button>
							</security:authorize>
							<div class="excel"></div>
							<!-- <a id="tbExport" stype="display:none"
								href="filePath/filename" download="filename"></a>
								<a id="tbPdfExport" stype="display:none"
								href="filePath/CustomerTariff.pdf" download="CustomerTariff.pdf"></a> -->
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
				<li><a>Report</a></li>
			</ol>
		</div>
		<div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"
									ng-click="multiSelect(displayedCollection)"> <i></i>
							</label></th>
							<th class="width_7 text-center"
								data-ng-repeat="column in messageHeaderList "
								data-ng-class={hide:(!column.visible)}
								rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
						</tr>
					</thead>
					<tbody ng-repeat="objTranslationItem in displayedCollection"
						ng-if="displayedCollection.length>0">
						<tr>
						<td><label class="i-checks m-b-none"> <input ng-disabled="objTranslationItem.quotationNo.indexOf('RR') ==-1 || objTranslationItem.mloshtname!='GNL'"
												type="checkbox" ng-model="objTranslationItem.select"
												id="select{{trIndex}}"><i></i></label></td>
							<td ng-repeat="column in messageHeaderList" ng-switch
								on="column.title" rowspan={{column.rowspan}}
								colspan={{column.colspan}}
								data-ng-class={hide:(!column.visible)}>
								<table style="width: 100%">
									<tr>
										<td class="width_10" ng-switch-when="Quotation">
										<a style="font-weight:bold"  href="#/quotation/view/{{objTranslationItem.quotationNo}}" target="_blank"
										 ng-bind="objTranslationItem.quotationNo" class="col-md-6 text-left control-label"
										ng-if="objTranslationItem.quotationNo.indexOf('QT') == -1 && objTranslationItem.quotationNo.indexOf('QO')>-1 " ><b>{{objTranslationItem.quotationNo}}</b></a>
										 <a style="font-weight:bold"  href="#/transhQuotList/view/{{objTranslationItem.quotationNo}}" target="_blank"
										 ng-bind="objTranslationItem.quotationNo" class="col-md-6 text-left control-label"
										 ng-if="objTranslationItem.quotationNo.indexOf('QO') == -1 && objTranslationItem.quotationNo.indexOf('QT')>-1"><b>{{objTranslationItem.quotationNo}}</b></a>
										 <a style="font-weight:bold"  href="#/customerRateRequest/view/{{objTranslationItem.quotationNo}}" target="_blank"
										 ng-bind="objTranslationItem.quotationNo" class="col-md-6 text-left control-label"
										 ng-if="objTranslationItem.quotationNo.indexOf('RRT') == -1 && objTranslationItem.quotationNo.indexOf('RR')>-1 "><b>{{objTranslationItem.quotationNo}}</b></a>
										 <a style="font-weight:bold"  href="#/tscustRateRequest/view/{{objTranslationItem.quotationNo}}" target="_blank"
										 ng-bind="objTranslationItem.quotationNo" class="col-md-6 text-left control-label"
										 ng-if="objTranslationItem.quotationNo.indexOf('RRT') == 0 "><b>{{objTranslationItem.quotationNo}}</b></a>
										 </td>
										<td class="width_10" ng-switch-when="Customer">{{objTranslationItem.mloshtname}}</td>
										<td class="width_10" ng-switch-when="Sector">{{objTranslationItem.sector}}</td>
										<td class="width_15" ng-switch-when="POL">{{objTranslationItem.pol}}</td>
										<td class="width_10" ng-switch-when="FPOD">{{objTranslationItem.fpod}}</td>
										<td class="width_10" ng-switch-when="Shipment">{{objTranslationItem.shipment}}</td>
										<td class="width_10" ng-switch-when="Valid From">{{objTranslationItem.validFrom}}</td>
										<td class="width_10" ng-switch-when="Valid To">{{objTranslationItem.validTo}}</td>
										<!-- 										<td class="width_10" ng-switch-when="Vessel">{{objTranslationItem.vessel}}</td> -->
										<td class="width_10" ng-switch-when="OF-M20">{{objTranslationItem.ofm20}}</td>
										<td class="width_10" ng-switch-when="OF-M40">{{objTranslationItem.ofm40}}</td>
										<td class="width_10" ng-switch-when="OF-D20">{{objTranslationItem.ofd20}}</td>
										<td class="width_10" ng-switch-when="OF-D40">{{objTranslationItem.ofd40}}</td>
										<td class="width_10" ng-switch-when="OF-R20">{{objTranslationItem.ofr20}}</td>
										<td class="width_10" ng-switch-when="OF-R40">{{objTranslationItem.ofr40}}</td>
										<td class="width_10" ng-switch-when="IMCO-D20">{{objTranslationItem.imcod20}}</td>
										<td class="width_10" ng-switch-when="IMCO-D40">{{objTranslationItem.imcod40}}</td>
										<td class="width_10" ng-switch-when="BAF -M20">{{objTranslationItem.bafm20}}</td>
										<td class="width_10" ng-switch-when="BAF -M40">{{objTranslationItem.bafm40}}</td>
										<td class="width_10" ng-switch-when="BAF -D20">{{objTranslationItem.bafd20}}</td>
										<td class="width_10" ng-switch-when="BAF -D40">{{objTranslationItem.bafd40}}</td>
										<td class="width_10" ng-switch-when="EWRI -M20">{{objTranslationItem.ewrim20}}</td>
										<td class="width_10" ng-switch-when="EWRI -M40">{{objTranslationItem.ewrim40}}</td>
										<td class="width_10" ng-switch-when="EWRI -D20">{{objTranslationItem.ewrid20}}</td>
										<td class="width_10" ng-switch-when="EWRI -D40">{{objTranslationItem.ewrid40}}</td>
										<td class="width_10" ng-switch-when="Status">{{objTranslationItem.quotType}}</td>
										<td class="width_10" ng-switch-when="POT">{{objTranslationItem.pot}}</td>
										<td class=" td-actions text-center" ng-switch-when="Action" ng-if="objTranslationItem.quotationNo.indexOf('RRT') == -1 && objTranslationItem.quotationNo.indexOf('RR')>-1 "><span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewQuotation(objTranslationItem.quotationNo)"></i>
							</span></td>
							<td class=" td-actions text-center" ng-switch-when="Action" ng-if="objTranslationItem.quotationNo.indexOf('RRT') == 0 "><span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewQuotation(objTranslationItem.quotationNo)"></i>
							</span></td>
									</tr>
								</table>
							</td>
						</tr>
					</tbody>
				</table>
				<div>
					<div colspan="12" align="center">
						<button class="btn btn-success" type="submit"
							ng-click="generateQuotation()">GENERATE
							RR</button>
					</div>
				</div>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>



<script type="text/ng-template" id="custTariffMailTemplate">

<div class="modal-header">Send Mail</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
  <textarea id="trrmailIds" name="trrmailIds" rows="4" cols="50" ng_model="freightReport.custEmailId">
</textarea>
  </div>
 </div> 
</div>
<div class="modal-footer">
<span style="color:red">Please re-confirm the search details before sending mail!</span>
 <button class="btn btn-info" type="button" ng-click="SendMailCustTariff()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>

