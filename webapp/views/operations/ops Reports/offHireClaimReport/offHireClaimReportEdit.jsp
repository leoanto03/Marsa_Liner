<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="offHireClaimReportAddForm"
					role="form" novalidate>

					<!-- Left Column -->
					<div class="row">
						<div class="col-md-6">
							<div class="form-group row">
								<label class="col-md-4 control-label"> Vessel <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6">
									<selectivity list="vesselList"
										property="offHireClaimReport.vesselCode" id="vessel_code"
										name="vessel_code" ng-model="offHireClaimReport.vesselCode"
										validation="required" friendly-name="Vessel Code"
										disabled="true" object="vesselCode"
										form-name="offHireClaimReportAddForm"></selectivity>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label"> Voyage <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6">
									<selectivity list="voyageList"
										property="offHireClaimReport.voyageCode" id="voyage_code"
										name="voyage_code" ng-model="offHireClaimReport.voyageCode"
										validation="required" friendly-name="Voyage Code"
										disabled="true" object="voyageCode"
										form-name="offHireClaimReportAddForm"></selectivity>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label"> Port Code <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-6">
									<selectivity list="portList"
										property="offHireClaimReport.portCode" id="port_code"
										name="port_code" ng-model="offHireClaimReport.portCode"
										validation="required" friendly-name="Port Code"
										disabled="true" object="portCode"
										form-name="offHireClaimReportAddForm"></selectivity>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Vessel Issue <span
									style="color: red;"> *</span></label>
								<div class="col-md-6">
									<textarea ng-model="offHireClaimReport.vesselIssue"
										id="vesselIssue" name="vesselIssue" validation="required"
										class="custom-scroll width_100 textareath" rows="5"></textarea>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Schedule Impact <span
									style="color: red;"> *</span></label>
								<div class="col-md-6">
									<textarea ng-model="offHireClaimReport.stoppage" id="stoppage"
										name="stoppage" validation="required"
										class="custom-scroll width_100 textareath" rows="5"></textarea>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">BERTHING DELAY DUE
									TO STOPPGE <span style="color: red;"> *</span>
								</label>
								<div class="col-md-6">
									<textarea ng-model="offHireClaimReport.berthingDelay"
										id="berthingDelay" name="berthingDelay" validation="required"
										class="custom-scroll width_100 textareath" rows="5"></textarea>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Remarks</label>
								<div class="col-md-6">
									<textarea ng-model="offHireClaimReport.remarks" id="remarks"
										name="remarks" class="custom-scroll width_100 textareath"
										rows="5"></textarea>
								</div>
							</div>
						</div>



						<!-- Right Column -->
						<div class="col-md-6">
							<div class="form-group row">
								<label class="col-md-4 control-label">Off Hire From </label>
								<div class="col-md-6">
									<!-- <bootstrapdatetimepicker  property="OffHireDate.offHireFrom" id="offHireFrom"></bootstrapdatetimepicker>  -->
									<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
										ng-model="offHireClaimReport.validFrom"
										property="offHireClaimReport.validFrom" id="validFrom"
										ng-blur="loadTime(this.id)" />
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Off Hire To </label>
								<div class="col-md-6">
									<!-- <bootstrapdatetimepicker  property="OffHireDate.offHireTo" id="offHireTo"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm"
										ng-model="offHireClaimReport.validTo"
										property="offHireClaimReport.validTo" id="validTo"
										ng-blur="loadTime(this.id)" />
								</div>

							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label"> Stoppage </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="totalLost" ng-model="offHireClaimReport.totalLost"
										ng-disabled="true" id="totalLost">
								</div>

							</div>
							<div class="form-group row">
								<label class="col-md-4 control-label">Charter Hire Rate
									(USD)</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" name="charterHireRate"
										ng-model="offHireClaimReport.charterHireRate"
										ng-disabled="true" id="charterHireRate">
								</div>

							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">OFF HIRE AMT (USD)</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" name="offHireAmt"
										ng-disabled="true" ng-model="offHireClaimReport.offHireAmt"
										id="offHireAmt">
								</div>

							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Bunker AMT (USD)</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" name="bunkerAmt"
										ng-disabled="true" ng-model="offHireClaimReport.bunkerAmt"
										id="offHireAmt">
								</div>

							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Total OFF HIRE AMT
									(USD)</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" name="totaloffHireAmt"
										ng-disabled="true"
										ng-model="offHireClaimReport.totaloffHireAmt" id="offHireAmt">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">SPEED UP COST FOR
									RECOVERY (USD)<span style="color: red;"> *</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" validation="required"
										name="recovery" ng-model="offHireClaimReport.costForRecovery"
										id="recovery">
								</div>
							</div>


							<div class="form-group row">
								<label class="col-md-4 control-label">TTL Cost (USD)</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" ng-disabled="true"
										name="ttlCost" ng-model="offHireClaimReport.ttlCost"
										id="ttlCost">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Amount Approved By
									Owner (USD)</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" ng-disabled="true"
										name="totaloffHireAmt"
										ng-model="offHireClaimReport.totaloffHireAmt"
										id="totaloffHireAmt">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Amt Difference
									(USD)</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-keypress="onlyNumber($event)" ng-disabled="true"
										name="amtDifference"
										ng-model="offHireClaimReport.amtDifference" id="amtDifference">
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label"> OWNERS APPROVED<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class="radio">
										<label> <input type="radio" name="ownerApproved"
											ng-model="offHireClaimReport.ownerApproved" value="Yes"
											required> Approve
										</label>
									</div>
									<div class="radio">
										<label> <input type="radio" name="ownerApproved"
											ng-model="offHireClaimReport.ownerApproved" value="No"
											required> Reject
										</label>
									</div>
									<div
										ng-show="offHireClaimReportAddForm.ownerApproved.$touched &&
                  offHireClaimReportAddForm.ownerApproved.$error.required">
										<span class="text-danger">OWNERS APPROVED is required</span>
									</div>
								</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Created By</label>
								<div class="col-md-5">{{offHireClaimReport.createdBy}}</div>
							</div>

							<div class="form-group row">
								<label class="col-md-4 control-label">Created Date</label>
								<div class="col-md-5">{{offHireClaimReport.createdDate}}</div>
							</div>

							<div class="form-group row"
								ng-if="offHireClaimReport.modifiedBy !=''">
								<label class="col-md-4 control-label">Modified By</label>
								<div class="col-md-5">{{offHireClaimReport.modifiedBy}}</div>
							</div>

							<div class="form-group row"
								ng-if="offHireClaimReport.modifiedBy !=''">
								<label class="col-md-4 control-label">Modified Date</label>
								<div class="col-md-5">{{offHireClaimReport.modifiedOn}}</div>
							</div>

						</div>
					</div>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> File Upload</label>
									<div class="col-md-5">
										<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />
											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-disabled="offHireClaimReport.addblock"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> </label>
									<div class="col-md-5">
										<div class=""
											ng-repeat="(tIndex, filelist) in offHireClaimReport.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/rca_dep/{{filelist.offclaimNo}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											<!-- <div ng-if="filelist.invoiceno!=''"
												style="padding-left: 368px;">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div> -->

											<div style="padding-left: 6px;">
												{{tIndex+1}} ) <a style="color: green"
													ng-click="downloadNewFile(tIndex)">{{filelist.filename}}</a>
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(filelist.filename)"
													data-toggle="tooltip" title="Delete file"
													ng-if="!filelist.filepath">
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</form>
			</div>
		</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">

					<button class="btn btn-success" type="button"
						ng-click="update(offHireClaimReport, ClaimValidateData)">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger" ng-click="cancel()" type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
					<!-- <button class="btn btn-info" type="button" ng-click="reset()">
						<i class="fa fa-undo"></i> Reset
					</button> -->
				</div>
			</div>
		</div>
	</div>
</div>