<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="cargoIncidentForm" novalidate
				method="post">
				<div class="row" style="display: math;">
					<!-- LEFT SIDE -->
					<div class="col-sm-12 col-md-6">
						<fieldset>

							<!-- Sector -->
							<div class="form-group">
								<label class="col-md-4 control-label">Sector</label>
								<div class="col-md-5">
									<selectivity list="sectorList" property="gfsCargoSum.sector"
										id="sector_id" object="sector" ng-model="gfsCargoSum.sector">
									</selectivity>
								</div>
							</div>

							<!-- Incident Date -->
							<div class="form-group">
								<label class="col-md-4 control-label">Incident Date</label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="gfsCargoSum.incidentDate"
										date-format="DD/MM/YYYY" form-name="vesselMasterForm"
										name="typFromDate" id="typFromDate"
										friendly-name="from Date"> </ng-bs3-datepicker>
								</div>
							</div>


							<!-- Vessel -->
							<div class="form-group">
								<label class="col-md-4 control-label">Vessel</label>
								<div class="col-md-5">
									<selectivity list="vesselList" property="gfsCargoSum.vesselId"
										id="vesselId" object="vessel" ng-model="gfsCargoSum.vesselId">
									</selectivity>
								</div>
							</div>

							<!-- Voyage -->
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage</label>
								<div class="col-md-5">
									<selectivity list="voyageList" property="gfsCargoSum.voyageNo"
										id="voyageNo" object="voyage" ng-model="gfsCargoSum.voyageNo">
									</selectivity>
								</div>
							</div>

							<!-- POL -->
							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-5">
									<selectivity list="port" property="gfsCargoSum.pol" id="pol_id"
										object="pol" ng-model="gfsCargoSum.pol"> </selectivity>
								</div>
							</div>
							
							<!-- File Upload -->
							<div class="form-group">
								<label class="col-md-4 control-label">File Upload </label>
								<div class="col-md-5">
									<div class="input-group">
										<input type="file" class="form-control btn-primary" multiple
											class="form-control input-sm" name="excelfile"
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

							<div class="col-sm-12 col-md-6 col-lg-6" style="margin-left: 33%;">
								<div class="" ng-repeat="(tIndex, filelist) in gfsCargoSum.files">
									<a id="cargoIncFileDownload{{tIndex}}" style="display: none"
										href="cargoIncPath/{{filelist.slno}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a>
									<div ng-if="filelist.slno!=''">
										{{tIndex+1}} ) <a href="cargoIncPath/{{filelist.slno}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
									</div>

									<div ng-if="filelist.slno==''">
										{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
										<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)"
											data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
									</div>
								</div>
							</div>

						</fieldset>
					</div>

					<!-- RIGHT SIDE -->
					<div class="col-sm-12 col-md-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Customer</label>
								<div class="col-md-5">
									<!-- typeahead-editable="true" allows free text input -->
									<input type="text" class="form-control input-sm"
										ng-model="gfsCargoSum.customer" name="customer"
										friendly-name="Customer"
										typeahead="c for c in customerList | filter:$viewValue | limitTo:10"
										typeahead-editable="true"
										placeholder="Type or select a customer" />
								</div>
							</div>




							<!-- Claim Amount -->
							<div class="form-group">
								<label class="col-md-4 control-label">Claim Amount</label>
								<div class="col-md-5">
									<input type="number" class="form-control input-sm"
										ng-model="gfsCargoSum.claimAmount">
								</div>
							</div>

							<!-- Claimee -->
							<div class="form-group">
								<label class="col-md-4 control-label">Claimee</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-model="gfsCargoSum.claimee">
								</div>
							</div>

							<!-- Is Amount Recovered -->
							<div class="form-group">
							<label class="col-md-4 control-label">Is Amount Recovered</label>
								<div class="col-md-5">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="type"
											ng-model="gfsCargoSum.isAmountRec" value="Y" /> <i></i> Yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="type"
											ng-model="gfsCargoSum.isAmountRec" value="N"
											ng-checked="true" /> <i></i> No
										</label>
									</div>
								</div>
							</div>

							<!-- Total Amount Recovered -->
							<div class="form-group">
								<label class="col-md-4 control-label">Amount Recovered</label>
								<div class="col-md-5">
									<input type="number" class="form-control input-sm"
										ng-model="gfsCargoSum.amountRec">
								</div>
							</div>

							<!-- Commodity -->
							<div class="form-group">
								<label class="col-md-4 control-label">Commodity</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-model="gfsCargoSum.commodity">
								</div>
							</div>

							<!-- Remark -->
							<div class="form-group">
								<label class="col-md-4 control-label">Remark</label>
								<div class="col-md-7">
									<textarea rows="4" cols="15" class="form-control input-sm"
										ng-model="gfsCargoSum.remark"></textarea>
								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<!-- Form Actions -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!-- Save -->
							<button class="btn btn-success" type="button"
								ng-click="isEditMode ? update() : save()">
								<i class="fa fa-save"></i> {{ isEditMode ? 'Update' : 'Save' }}
							</button>

							<!-- Reset -->
							<button class="btn btn-info" type="button"
								ng-click="resetForm()">
								<i class="fa fa-refresh"></i> Reset
							</button>

							<!-- Cancel -->
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>
