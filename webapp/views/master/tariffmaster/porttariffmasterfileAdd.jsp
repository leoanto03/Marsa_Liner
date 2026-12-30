<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb padding-left-0">
					<li><a> Master </a></li>
					<li><a>Tariff Master</a></li>
					<li><a>Port tariff Master Add</a></li>

				</ol>
			</div>
		<div class="panel-body">
			<form class="form-horizontal" name="porttariffDataForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-4 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="!isEdit">
								<label class="col-md-4 control-label"
									>Port<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="polList" property="porttariffData.port"
										ng-if="!porttariffValidate.isEdit" id="port"></selectivity>
								</div>
							</div>

							<div class="form-group" ng-if="isEdit">
								<label class="col-md-4 control-label"
									>Port<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<label class="control-label">{{porttariffData.port}}
									</label>
								</div>
							</div>

							

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-6">
						<fieldset>

							<div class="form-group" ng-if="!isEdit">
								<label class="col-md-4 control-label">From Date<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<ng-bs3-datepicker ng-model="porttariffData.fromdate"
										friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
										id="fromdate{{trIndex}}" placeholder='dd/mm/yyyy'
										date-format="DD/MM/YYYY" />
								</div>
							</div>

							<div class="form-group" ng-if="isEdit">
								<label class="col-md-4 control-label">From Date<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<ng-bs3-datepicker ng-model="porttariffData.fromdate"
										friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
										id="fromdate{{trIndex}}" placeholder='dd/mm/yyyy'
										date-format="DD/MM/YYYY"/>
								</div>
							</div>
							
							<div class="form-group" ng-if="!isEdit">
								<label class="col-md-4 control-label">To Date</label>
								<div class="col-md-5">
									<ng-bs3-datepicker ng-model="porttariffData.todate"
										friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
										id="todate{{trIndex}}" placeholder='dd/mm/yyyy'
										date-format="DD/MM/YYYY" />
								</div>
							</div>

							<div class="form-group" ng-if="isEdit">
								<label class="col-md-4 control-label">To Date</label>
								<div class="col-md-5">
									<ng-bs3-datepicker ng-model="porttariffData.todate"
										friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
										id="todate{{trIndex}}" placeholder='dd/mm/yyyy'
										date-format="DD/MM/YYYY" />
								</div>
							</div>

						</fieldset>
					</div>
				</div>
				<br> <br>

				<div class="form-actions">
					<div class="row">


						<div class="col-md-12">
							<button type="button" class="btn btn-success btn-m"
								ng-click="exportPortTariffData()">
								<i class="fa fa fa-file-excel-o zoom"></i> Export Port Tariff
							</button>
							<a id="tbExcelExport" stype="display:none"
								href="filePath/ActiveTariffExport.xls"
								download="ActiveTariffExport.xls"></a> <a id="tbPdfExport"
								stype="display:none" href="filePath1/QtyVSRate.xls"
								download="QtyVSRate.xls"></a>
						</div>



					</div>
				</div>


				<div class="table-responsive"
					style="border: 0px solid Red; min-height: 208px;">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1 text-center">SELECT</th>
								<th colspan=1 class="width_1 text-center">S.No<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_1 text-center">From Date<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Attachment Files<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Files<span
									style="color: red;">*</span>
								</th>
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in porttariffData.porttariffDataDet">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

								<td><label class="i-checks m-b-none" ng-model="row.siNo">{{row.siNo}}</label>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<ng-bs3-datepicker ng-model="row.fromdatefile"
												friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
												id="fromdate{{trIndex}}" placeholder='dd/mm/yyyy'
												date-format="DD/MM/YYYY" />
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<!-- ADDED BY Mohamed -->
										<div class="col-md-12">
											<div class="input-group">
												<input type="file" class="form-control input-sm"
													friendly-name="File Upload" name="files"
													ng-model="row.files" form-name="agencyTariffAddForm"
													onchange="angular.element(this).scope().uploadFile(this,angular.element(this).scope().$index)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-disabled=" row.addblock" ng-click="adduploadfiles()"
														data-toggle="tooltip" id="File{{trIndex}}"
														title="Add File" form-name="agencyTariffAddForm">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<div class="input-group">
												<div class="">
													<a id="tbnewExport{{tIndex}}" style="display: none"
														href="quotationfilePath/{{row.atmidcode}}/{{row.files}}"
														download="{{row.files}}"></a> <a
														href="quotationfilePath/{{row.atmidcode}}/{{row.files}}"
														download="{{row.files}}" style="color: green">{{row.files}}</a>
												</div>
											</div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5" id="AddOrRmvebtn">
						<button
							ng-click="addCredRow(porttariffData.porttariffDataDet)"
							class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button
							ng-click="removeCredRow(porttariffData.porttariffDataDet)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<!-- /padding-right-5 - /AddOrRmvebtn -->
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
								type="button" class="btn btn-success"
								ng-click="save(porttariffDataForm,porttariffData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button ng-model="add" class="btn btn-success" ng-if="isEdit"
								type="button" class="btn btn-success"
								ng-click="update(porttariffDataForm,porttariffData)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
