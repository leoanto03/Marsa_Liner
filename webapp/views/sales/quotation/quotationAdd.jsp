<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/templates/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quotationForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">CUSTOMER <span
									style="color: red">*</span></label>
								<div class="col-md-7">


									<selectivity list="customerList" property="quotation.customer"
										id="customer_id" ng-model="quotation.customer"
										name="customer_id" validation="required"
										friendly-name="CUSTOMER" disabled="createQuote"
										form-name="quotationForm" disabled="disabled"></selectivity>



								</div>
								<div class="col-md-2" ng-if="quotation.uploadPhoto !=''">
								<img src="img/quotation.uploadPhoto" class="thumb-image"
									data-ng-if="edit" style="max-height: 50px; width: 70px;">
							</div>
							<label class="col-md-3 control-label" style="margin-top: 3%;">File upload</label>
							<div class="col-md-6 inputGroupContainer">
								<div class="input-group">
									<div id="image-holder"></div>
									<input type="file" class="form-control" name="uploadPhoto"
										ng-model="quotation.uploadPhoto" id="fileUpload"
										form-name="quotationForm" style="margin-top: 6%;"
										onchange="angular.element(this).scope().uploadDoc(this)"
										accept=".xls,.png,.jpg" /> <br>
								</div>
								<br>
								<button class="btn btn" type="button" ng-click="fileUpload()">Upload</button>
							</div>
							</div>

							<!-- 
							<div class="form-group "
								ng-if="quotation.quotationType=='ONEOFF'">
								<label class="col-md-5 control-label">TRIP NO</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" name="tripNo"
										id="tripNo" ng-model="quotation.tripNo" />
								</div>
							</div> -->


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">QUOTATION DT <span
									style="color: red">*</span></label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm"
										name="dataOfIssues" id="dataOfIssues"
										ng-model="quotation.dataOfIssues" disabled
										friendly-name="Date of Issue" disabled="disabled" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">QUOTATION
									TYPE <span style="color: red">*</span>
								</label>
								<div class="col-md-7">

									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="quotationForm"
										disabled="disabled"></selectivity>



								</div>
							</div>

						</fieldset>
					</div>


				</div>


				<div>
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_9 text-center">LOL <span
								style="color: red">*</span></th>
							<th colspan=1 class=" width_9 text-center">LOD <span
								style="color: red">*</span></th>
							<th colspan=1 class=" width_10 text-center">CURRENCY <span
								style="color: red">*</span></th>
							<th colspan=1 class="width_13 text-center">VALID FROM <span
								style="color: red">*</span></th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in quotation.quotationportpair"
							ng-controller="quotationtableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_9"><selectivity list="portList"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										disabled="createQuote" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_9"><selectivity list="portList"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										disabled="createQuote" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_10"><selectivity list="row.currencyList"
										property="row.currency" id="currency{{trIndex}}"
										ng-model="row.currency" validation="required"
										name="currency{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(currency)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
								<td class=" width_10"><ng-bs3-datepicker
										ng-disabled="createQuote" data-ng-model="row.validFrom"
										id="validFrom{{trIndex}}" name="validFrom{{trIndex}}"
										data-ng-change="checkDatesCL(row.validFrom)"
										friendly-name="Valid From" validation="required" /></td>
								<td class=" width_10"><ng-bs3-datepicker
										data-ng-model="row.validTill" id="validTill{{trIndex}}"
										name="validTill{{trIndex}}"
										data-ng-change="checkDatesCL(row.validTill)"
										friendly-name="Valid Till" /></td>
								<td class=" width_1" rowspan=2>
									<button ng-click="addslab(row,trIndex)"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Add Slab">
										<i class="fa fa-plus"></i>
									</button>
								</td>

							</tr>
							<tr>
								<td colspan="7">
									<table class="table table-striped b-t b-light">
										<tr>
											<th colspan=1 class="width_9 text-center"></th>
											<th colspan=1 class=" width_9 text-center">FROM WEIGHT <span
												style="color: red">*</span></th>
											<th colspan=1 class=" width_10 text-center">TO WEIGHT <span
												style="color: red">*</span></th>
										</tr>
										<tbody ng-repeat="(wtIndex, wtrow) in row.weightslab">
											<tr>

												<td colspan=1 class=" width_9 text_center"><label
													class="i-checks m-b-none"> <input type="checkbox"
														ng-model="wtrow.select" id="wtrowsection{{trIndex}}">
														<i></i>
												</label></td>

												<td colspan=1 class=" width_18" ng-if="wtIndex==0"><input
													type="text" class="form-control input-sm text-right"
													name="fromweight{{trIndex}}{{wtIndex}}"
													id="fromweight{{trIndex}}{{wtIndex}}"
													ng-model="wtrow.fromweight" disabled /></td>

												<td colspan=1 class=" width_18" ng-if="wtIndex!=0"><input
													type="text" class="form-control input-sm text-right"
													name="fromweight{{trIndex}}{{wtIndex}}"
													id="fromweight{{trIndex}}{{wtIndex}}"
													ng-model="wtrow.fromweight" /></td>

												<td colspan=1 class=" width_18" ng-if="wtIndex==0"><input
													type="text" class="form-control input-sm text-right"
													name="toweight{{trIndex}}{{wtIndex}}"
													id="toweight{{trIndex}}{{wtIndex}}"
													ng-model="wtrow.toweight" disabled /></td>

												<td colspan=1 class=" width_18" ng-if="wtIndex!=0"><input
													type="text" class="form-control input-sm text-right"
													name="toweight{{trIndex}}{{wtIndex}}"
													id="toweight{{trIndex}}{{wtIndex}}"
													ng-model="wtrow.toweight" /></td>

												<td class=" width_20">
													<button ng-click="doubleshowTable(wtrow.wid,row.id)"
														class="btn btn-sm  btn-primary" type="button"
														data-toggle="tooltip" title="Charges">
														<i class="fa fa-bolt"></i>
													</button>


													<button ng-click="copyQuot(wtrow.wid,row.id)"
														ng-if="wtIndex!=0" class="btn btn-sm  btn-success"
														type="button" data-toggle="tooltip" title="Copy"
														ng-disabled="row.disabled">
														<i class="fa fa-copyright"></i>
													</button>
													<button
														ng-click="wtrow.select=true;removeslab(wtIndex,quotation.quotationportpair,trIndex)"
														ng-if="wtIndex!=0" class="btn btn-sm  btn-danger"
														type="button" data-toggle="tooltip" title="Remove Slab">
														<i class="fa fa-trash"></i>
													</button>
												</td>

											</tr>
											<tr>
												<td colspan="7">
													<div id="handsondiv{{row.id}}{{wtrow.wid}}"
														ng-show="addindex==row.id+''+wtrow.wid ">
														<div
															style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
															<div id="handson{{row.id}}{{wtrow.wid}}"
																class="handsontable"></div>
														</div>
													</div>
												</td>
											</tr>
										</tbody>
									</table>
								</td>
							</tr>
						</tbody>
					</table>

					<button ng-click="addRow()" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow()" class="btn btn-sm btn-danger"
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
											ng-click="submit(quotationForm,quotation)" id="quotationsave">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate(quotationForm,quotation)">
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
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class="padding-left-10"> <a
				class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
					Algorithm </a>
			</span>
		</div>
	</div>
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Quotation Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Quotation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Quotation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
