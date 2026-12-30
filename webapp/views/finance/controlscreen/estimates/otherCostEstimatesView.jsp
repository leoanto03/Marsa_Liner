<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a> Finance </a></li>
				<li><a> Control Screen </a></li>
				<li><a> Other Cost Estimates View </a></li>
			</ol>
		</div>
		<br> <br> <input type="hidden" value="${form_code}"
			id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="vessel"
										ng-model="otherCostHdr.vessel" name="vessel" property="vessel"
										ng-disabled='true'>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="voyage_id"
										ng-model="otherCostHdr.voyage" name="voyage" property="voyage"
										ng-disabled='true'>
								</div>
							</div>

						</fieldset>
					</div>
				<!-- 	<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Port Code</label>
								<div class="col-md-6 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="port_id"
										ng-model="otherCostHdr.port" name="port" property="port"
										ng-disabled='true'>
								</div>
							</div>
						</fieldset>
					</div> -->

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label">Attachment</label>
										<div class="col-md-4">
									<div ng-repeat="(tIndex, filelist) in otherCostHdr.otherCostDlt[0].files_Dlt">
										<a id="tbnewExport{{tIndex}}" style="display: block"
											href="/MARSALINER{{filelist.filePath}}/{{filelist.fileName}}"
											download="{{filelist.fileName}}"></a> {{tIndex+1}} ) <a
											ng-click="downloadNewFile_Dlt(tIndex)" style="color: green">
											{{filelist.fileName}}</a>
									</div>
								</div>
									</div>

							</fieldset>
					</div>
				</div>
				<br> <br>
				<div class="table-responsive"
					style="border: 0px solid Red; min-height: 208px;">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1 text-center">SELECT</th>
								<th colspan=1 class="width_1 text-center">Dr.Account<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_1 text-center">Dr.Sub Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Cr.Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Cr.Sub Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Port<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Other Cost Total
									({{otherCostTotal | number:3}})</th>
								<th colspan=1 class="width_1 text-center">Other Remarks<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Approved Date<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Approved JVPR No<span
									style="color: red;">*</span>
								</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in otherCostHdr.otherCostDlt"
							ng-controller="tableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										disabled="disabled"><i></i></label></td>

								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-1 control-label ">{{row.accountHeadName}}</label>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<!-- ADDED BY Mohamed -->
										<div class="col-xs-12">
											<label class="col-md-1 control-label ">{{row.drSubAccountCode}}</label>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-1 control-label ">{{row.crAccountHeadName}}</label>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<label class="col-md-1 control-label ">{{row.crSubAccountCode}}</label>
										</div>
									</div>
								</td>


								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="port{{trIndex}}" ng-model="row.port" name="voyage"
												property="row.port"
												friendly-name="{{ 'Row' + $index + '(port)'}}"
												name="{{ 'Row' + $index + '(port)'}}"
												form-name="estimatesForm" ng-disabled='true'>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
												name="bcAmount{{trIndex}}" validation="numeric|required"
												ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
												ng-keyup="totalCal('other','all')"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}"
												ng-disabled='true'>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="otherRemarks{{trIndex}}" ng-model="row.otherRemarks"
												name="otherRemarks{{trIndex}}" ng-disabled='true'>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="approvedDt{{trIndex}}" ng-model="row.approvedDt"
												name="approvedDt{{trIndex}}" ng-disabled="true">
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<span><a class="col-md-1 control-label"
												style="color: blue;"
												ng-click="printJournalVoucherDiv(row.journalNo)"> <span
													class="tool-tip-span font-blue">{{row.journalNo}}</span>
											</a></span>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<!-- <div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow(otherCostHdr.otherCostDlt)"
							class="btn btn-sm btn-info" tooltip="Add Row" type="button"
							disabled="disabled">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow(otherCostHdr.otherCostDlt)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete"
							disabled="disabled">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div> -->
					<!-- /padding-right-5 - /AddOrRmvebtn -->
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 text-center">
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
