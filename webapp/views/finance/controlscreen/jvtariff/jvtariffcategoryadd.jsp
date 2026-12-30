<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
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
							<div class="form-group ">
								<label class="col-md-5 control-label">JV Type</label>
								<div class="col-md-7">
									<selectivity list="jvPartnerList" property="jvtariff.jvpartner"
										id="jvpartner_id" ng-model="jvtariff.jvpartner"
										name="jvpartner_id" validation="required"
										friendly-name="JV PARTNER" form-name="jvtariffForm"></selectivity>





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



						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>
							<div class="form-group" ng-if=edit>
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

							<div class="form-group " ng-if=!edit>
										<label class="col-md-5 control-label">Cust Category</label>
										<div class="col-md-7">

											<select id="txtCustomerCate" multiple="multiple"
												name="multiselect[]" ng-model="jvtariff.selectedCustomerCategory"
												ng-options="option.text for option in custCateList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in custCateList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.name}}"></option>
											</select>

										</div>
							</div>



						</fieldset>
					</div>

				</div>
				<div class="" ng-repeat="(tIndex, table) in jvtariff.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>

							<th colspan=1 class="width_13 text-center">SECTOR</th>
							<th colspan=1 class="width_13 text-center">SLOT</th>
							<th colspan=1 class="width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">VALID FROM</th>
							<th colspan=1 class="width_10 text-center">VALID TILL</th>
							<th colspan=1 class="width_10 text-center">Remarks</th>
							<th colspan=1 class="width_10 text-center">IS TBL</th>
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="tableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>

								<td><selectivity list="sectorList" property="row.sector"
										id="service{{trIndex}}" ng-model="row.sector"
										name="service{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SECTOR)'}}"
										form-name="jvtariffForm"></selectivity></td>
								<td><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SLOT)'}}"
										form-name="jvtariffForm"></selectivity></td>
								<td><selectivity list="portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="jvtariffForm"></selectivity></td>
								<td><selectivity list="portList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="jvtariffForm"></selectivity></td>

								<td>
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom" id="subValidfrom{{trIndex}}"
											ng-model="row.subValidFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</td>
								<td>
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo" id="subValidTo{{trIndex}}"
											ng-model="row.subValidTo" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</td>
								<td><textarea ng-model="row.remarks" id="remarks" rows="2"
										class="form-control"></textarea></td>
										<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.tbltariff" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td>
								   <button ng-click="copyJv(trIndex,row)" ng-if="trIndex!=0" class="btn btn-sm  btn-primary" type="button" data-toggle="tooltip" title="Copy">
          <i class="fa fa-copyright"></i>
         </button>
								</td>
							</tr>
							<tr>
								<td colspan="11">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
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
											<i class="fa fa-close"></i> Cancel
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