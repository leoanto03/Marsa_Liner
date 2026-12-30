<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}

.multiselect {
	width: 200px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="jvtariffForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>
						 
							<div class="form-group" ng-if="edit && category">
								<label for="inputPassword" class="col-md-5 control-label">Cust
									Category</label>
								<div class="col-md-7 ">

									<selectivity list="custCateList" property="jvtariff.jvCategory"
										id="jvCategory_id" name="jvCategory_id"
										ng-model="jvtariff.jvCategory"
										friendly-name="Customer Category" validation="required"
										form-name="jvtariffForm"></selectivity>

								</div>
							</div>

							<div class="form-group " ng-if="!edit && category">
								<label class="col-md-5 control-label">Cust Category</label>
								<div class="col-md-7">

									<select id="txtCustomerCate" multiple="multiple"
										name="multiselect[]"
										ng-model="jvtariff.selectedCustomerCategory"
										ng-options="option.text for option in custCateList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in custCateList"
											value="{{getOptionId(option)}}"
											ng-selected="isOptionSelected(option)"
											data-ng-bind-template="{{option.name}}"></option>
									</select>

								</div>
							</div>

							<div class="form-group" ng-if="edit && !category">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="customerList" property="jvtariff.customer"
										id="customer_id" ng-model="jvtariff.customer"
										name="customer_id" validation="required"
										friendly-name="CUSTOMER" form-name="jvtariffForm"></selectivity>




								</div>
							</div>
							<div class="form-group " ng-if="!edit && !category">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<select id="txtCustomer" multiple="multiple"
										name="multiselect[]" ng-model="jvtariff.selectedCustomer"
										ng-options="option.text for option in customerList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in customerList"
											value="{{getOptionId(option)}}"
											ng-selected="isOptionSelected(option)"
											data-ng-bind-template="{{option.name}}"></option>
									</select>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">Date of Issue</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date"
										id="dataOfIssuesDate">
										<input type="text" class="form-control input-sm"
											name="dataOfIssues" id="dataOfIssues"
											ng-model="jvtariff.dataOfIssues" placeholder='dd/mm/yyyy'
											friendly-name="Date of Issue" validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>



								</div>
							</div>

							<div class="form-group" ng-show="jvtariff.jvType == 'oneOff'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="jvtariff.vessel"
										id="vessel_id" ng-model="jvtariff.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="jvtariffForm"></selectivity>




								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Rate
									Type</label>
								<div class="col-md-7 ">

									<selectivity list="jvTypeList" property="jvtariff.jvType"
										id="jvType_id" name="jvType_id" ng-model="jvtariff.jvType"
										friendly-name="JV TYPE" validation="required"
										form-name="jvtariffForm"></selectivity>

								</div>
							</div>

							<div class="form-group" ng-show="jvtariff.jvType == 'oneOff'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">

									<selectivity list="voyageList" property="jvtariff.voyage"
										id="voyage_id" ng-model="jvtariff.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="jvtariffForm"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>

				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">

						<div class="form-group">
							<label class="col-md-3 control-label">File Upload </label>
							<div class="col-md-7">
								<div class="input-group">
									<input type="file" class="form-control btn-primary"
										name="excelfile"
										onchange="angular.element(this).scope().uploadFile(this)" />

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip"
											title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
								</div>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in jvtariff.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filelist.filepath}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.quotation!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.quotation==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
					</div>
				</div>
				<div class="">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">Terms Of
									Shipment</th>
							<th colspan=1 class="width_10 text-center">SLOT</th>
							<th colspan=1 class="width_10 text-center">SUB SLOT</th>
							<th colspan=1 class="width_10 text-center">POL</th>
							<th class="width_20 text-center" colspan="3">POT</th>
							<th></th>
							<th colspan=1 class=" width_10 text-center">FPOD</th>
							<th colspan=1 class="width_10 text-center">VALID FROM</th>
							<th colspan=1 class="width_10 text-center">VALID TILL</th>
							<th colspan=1 class="width_10 text-center">Remarks</th>
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in jvtariff.chargesDetails"
							ng-controller="tsjvtarifftableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
									<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="termsofshipmentList"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}" nextvalue="pol{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Terms Of Shipment )'}}"
												form-name="jvtariffForm"  ></selectivity>


										</div>
									</div>
								</td>
								
								<td> <selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SLOT)'}}"
										form-name="jvtariffForm"></selectivity>
       </td><td> 
         	  <selectivity list="subSlotList" property="row.subslot"
										id="subslot{{trIndex}}" ng-model="row.subslot"
										name="subslot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SLOTSUB)'}}"
										form-name="jvtariffForm"></selectivity>
		
     
         
         </td>
		 <td><selectivity list="portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="jvtariffForm"></selectivity></td>
								 
								<td colspan=2 class="width_20">
									<div class="row">
										<div
											ng-class="{'col-xs-12':row.potList.length==1,'col-xs-6':row.potList.length==2,'col-xs-4':row.potList.length==3,'col-xs-3':row.potList.length==4,'col-xs-2':row.potList.length==5,'col-xs-1':row.potList.length>=6}"
											ng-repeat="(portIndex, pot) in row.potList"
											ng-controller="transJvtablepotCtrl">


											<selectivity list="portList" property="pot.pot"
												id="pot{{portIndex}}{{trIndex}}" ng-model="pot.pot"
												validation="required" name="pot{{portIndex}}{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(POT'+portIndex+')'}}"
												form-name="jvtariffForm" disabled="disabled"></selectivity>




										</div>
									</div>
								</td>

								<td class="width_1">

									<button ng-click="addPort(row.potList,trIndex)"
										class="btn btn-sm btn-primary" type="button"
										tooltip="Add Port" ng-disabled="disabled">
										<i class="fa  fa-anchor"></i>
									</button>
								</td>
								<td class="width_1">
									<button ng-click="removePort(row.potList,trIndex)"
										class="btn btn-sm btn-primary" type="button"
										tooltip="Add Port" ng-disabled="disabled">
										<i class="fa  fa-trash"></i>
									</button>
								</td>
								<td><selectivity list="portList" property="row.fpod"
										id="pod{{trIndex}}" ng-model="row.fpod" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="jvtariffForm"></selectivity></td>
								<td><ng-bs3-datepicker data-ng-model="row.subValidFrom"
										date-format="DD/MM/YYYY" /></td>
								<td><ng-bs3-datepicker data-ng-model="row.subValidTo"
										date-format="DD/MM/YYYY" /></td>
								<td><textarea ng-model="row.remarks" id="remarks" rows="2"
										class="form-control"></textarea></td>

								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>

								</td>

								<td>
									<button ng-click="copyJv(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
							<tr>
								<td colspan="12">

									<div id="handsondiv{{trIndex}}" style="display: block"
										ng-show="addindex==trIndex">
										<table>
											<thead>
												<tr>
													<th colspan="7"></th>
												</tr>
											</thead>
											<tr>
													<td colspan="2">
													<selectivity list="jvPartnerList" property="row.jvpartner"
										id="jvpartner{{trIndex}}" ng-model="row.jvpartner" validation="required"
										name="jvpartnere{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(JV TYPE)'}}"
										form-name="jvtariffForm"></selectivity>
													
													</td>

												<td colspan="5"><div
														style="width: 100%; padding-left: 4px; height: 200px; overflow: inherit; z-index: 9999999;">

														<div id="handson0{{trIndex}}" class="handsontable"></div>
													</div> <br></td>

											</tr>
											<tr ng-repeat="(portIndex, pot) in row.potList">
											<td colspan="2">
											<selectivity list="jvPartnerList" property="pot.jvpartner"
										id="jvpartner{{trIndex}}{{portIndex}}" ng-model="pot.jvpartner" validation="required"
										name="jvpartner{{trIndex}}{{portIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(JV TYPE)'}}"
										form-name="jvtariffForm"></selectivity>
													
													</td>
												<td colspan="5">
													<div
														style="width: 100%; padding-left: 4px; height: 200px; overflow: inherit; z-index: portIndex +1;">

														<div id="handson{{portIndex+1}}{{trIndex}}"
															class="handsontable"></div>
													</div>


												</td>

											</tr>
											<tr>
											<td colspan="2">
											</td>
												<td colspan="5">
													<div id="handsonresult{{trIndex}}" class="handsontable"
														style="width: 100%; height: 200px; overflow: inherit; z-index: 99;"></div>
												</td>
											</tr>
										</table>




									</div>
								</td>
							</tr>
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit(jvtariffForm)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate(jvtariffForm)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>

</div>
