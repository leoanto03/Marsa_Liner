<style>
.list-unstyled {
	max-height: 15em;
	overflow-y: auto;
	overflow-x: hidden;
	background: rgb(255, 255, 255);
	border-radius: 4px;
	box-shadow: rgba(0, 0, 0, 0.15) 0px 1px 5px 1px, rgba(0, 0, 0, 0.2) 0px
		10px 16px 0px;
	position: absolute;
	white-space: nowrap;
	z-index: 1000000;
}

.important-message {
	font-weight: bold;
}

/* Button spacing and alignment */
.button-group {
	display: flex;
	justify-content: center;
	gap: 1rem;
	margin-top: 1.5rem;
}

/* Previous button - purple */
.btn-prev {
	background-color: #6f42c1;
	color: #fff;
	border: none;
	padding: 0.5rem 1.25rem;
	border-radius: 4px;
}

/* Save button - green (Bootstrap success already handles this) */
.btn-save {
	padding: 0.5rem 1.25rem;
}

/* Next button - blue */
.btn-next {
	background-color: #007bff;
	color: #fff;
	border: none;
	padding: 0.5rem 1.25rem;
	border-radius: 4px;
}

/* Hover states (optional) */
.btn-prev:hover, .btn-next:hover {
	opacity: 0.85;
}

.toggleBlock-currsor {
	background-color: #007bff;
	/* You can change this to your preferred color */
	color: white; /* Text color */
	text-align: center; /* Center align the text */
	font-weight: bold; /* Optional: Make text bold */
	cursor: pointer; /* Makes it clickable (hand icon) */
	padding: 10px 15px; /* Optional: Better spacing */
	border-radius: 4px; /* Optional: Rounded corners */
}

.toggleBlock-currsor:hover {
	background-color: #0056b3;
}

.table td {
	vertical-align: middle;
}
</style>

<div class="panel-body">
	<div class="tab1-container" style="margin-bottom: 40px;">

		<div class="panel-heading bold toggleBlock-currsor"
			ng-click="toggleBlock('testingPerformed')">TESTING PERFORMED</div>

		<div class="table-responsive " id="testingPerformed">
			<table class="table table-striped b-t b-light">
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="sorting width_5"></th>
						<th class="sorting width_10">Testing Type <span style="color: red;">*</span></th>
						<th class="sorting width_20">Result <span style="color: red;">*</span></th>
						<th class="sorting width_10">Status After Fix <span style="color: red;">*</span></th>
						<th class="sorting width_10">Date of Test <span style="color: red;">*</span></th>
						<th class="sorting width_10">Tested By <span style="color: red;">*</span></th>
						<th class="sorting width_5">Action</th>
					</tr>
				</thead>

				<tbody ng-repeat="(trIndex, row) in rcaSupportTab5.rcaTab5Details">
					<tr>

						<!-- <td ng-bind="row.testcase ? row.testcase : ('Test Case - ' + ($index + 1))"></td> -->
						<td ng-bind="row.testcase"></td>

						<td>
							<div ng-if="row.testPerformedD != 'Other'">
								<selectivity list="testsPerformedList"
									property="row.testPerformedD" id="testPerformedD"></selectivity>
							</div>
							<div ng-if="row.testPerformedD == 'Other'">
								<input type="text" class="form-control input-sm"
									ng-model="row.testPerformedM" name="testPerformedM" />
							</div>
						</td>

						<td><textarea
								class="form-control input-sm custom-scroll width_250 resize-none"
								rows="2" ng-model="row.resultofTesting"></textarea></td>

						<td><selectivity list="statusAfterFixList"
								property="row.statusAftFix" id="statusAftFix"></selectivity></td>

						<td><ng-bs3-datepicker data-ng-model="row.dateofTest"
								date-format="DD/MM/YYYY" name="dateofTest" id="dateofTest" /></td>

						<td><input type="text" class="form-control input-sm"
							ng-model="row.testedBy" name="testedBy" /></td>

						<td>
							<!-- Show buttons only for the last row --> <span
							ng-if="$index === rcaSupportTab5.rcaTab5Details.length - 1">
								<button ng-click="addRemittancePaidRow(row)"
									class="btn btn-sm btn-info" tooltip="Add Row" type="button">
									<i class="fa fa-plus"></i>
								</button> <!-- Only show delete if more than 1 row -->
								<button ng-if="rcaSupportTab5.rcaTab5Details.length > 1"
									ng-click="removeRemittancePaidRow(row)"
									class="btn btn-sm btn-danger" tooltip="Delete" type="button">
									<i class="fa fa-trash-o"></i>
								</button>
						</span>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<form id="tab1Form" style="margin-right: 45px;">
			<div class="row book-widget-row form-horizontal">
				<div class="col-sm-12 col-md-9 col-lg-9">
					<fieldset>
						<br>
						<!-- <div class="form-group"
							ng-if="rcaSupportTab5.testPerformedD != 'Other'">
							<label class="col-md-6 control-label">Tests Performed<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<selectivity list="testsPerformedList"
									property="rcaSupportTab5.testPerformedD" id="testPerformedD"></selectivity>
							</div>
						</div>

						<div class="form-group"
							ng-if="rcaSupportTab5.testPerformedD == 'Other'">
							<label class="col-md-6 control-label">Tests Performed<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-model="rcaSupportTab5.testPerformedM" name="testPerformedM" />
							</div>
						</div> -->

						<!-- <div class="form-group">
							<label class="col-md-6 control-label">Regression Testing<span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="regressionTestingList"
									property="rcaSupportTab5.regressionTesting"
									id="regressionTesting"></selectivity>
							</div>

						</div> -->

						<!-- <div class="form-group"
							ng-if="rcaSupportTab5.regressionTesting == 'Yes'">
							<label class="col-md-6 control-label">Regression Testing
								Details<span style="color: red;">*</span></label>
							<div class="col-md-5">
								<selectivity list="regressionChecklistItems"
									property="rcaSupportTab5.regressionTestDlt"
									id="regressionTestDlt"></selectivity>
							</div>

						</div> -->

						<div class="form-group">
							<label class="col-md-6 control-label">Final Status
							<!-- <span style="color: red;">*</span> -->
							</label>
							<div class="col-md-5">
								<selectivity list="statusAfterFixList"
									property="rcaSupportTab5.finalstatusAftFix"
									id="finalstatusAftFix"></selectivity>
							</div>

						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Final Date of Test
							<!-- <span style="color: red;">*</span> -->
							</label>
							<div class="col-md-5">

								<ng-bs3-datepicker
									data-ng-model="rcaSupportTab5.finaldateofTest"
									date-format="DD/MM/YYYY " name="finaldateofTest"
									id="finaldateofTest" validation="required"
									friendly-name="finaldateofTest" />
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Final Tested By</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-model="rcaSupportTab5.finaltestedBy" name="finaltestedBy" />
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Final Remarks</label>
							<div class="col-md-5">
								<!-- ng-if="!edit" -->
								<textarea type="text" class="form-control input-sm"
									class="custom-scroll width_250 resize-none" rows="2"
									ng-model="rcaSupportTab5.finalremarks"></textarea>
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label">Attachment</label>
							<div class="col-md-4">
								<input type="file" class="form-control"
									onchange="angular.element(this).scope().uploadFile(this, 'tab5')"
									multiple />
								<div ng-repeat="(tIndex1, file) in rcaSupportTab5.tb5_files">
									<a id="tbnewExport5{{tIndex1}}" style="display: none"
										href="/MARSALINER{{file.filePath}}/{{file.fileName}}"
										download="{{file.fileName}}"></a> {{tIndex1+1}} ) <a
										ng-click="downloadNewFile('tbnewExport5'+tIndex1)"
										style="color: green">{{file.fileName}}</a>
									<button ng-click="deleteuploadfiles(tIndex1,'tab5')"
										ng-if="!file.filePath">
										<i class="fa fa-trash"></i>
									</button>
								</div>
							</div>
							<div class="col-md-2">
								<button class="btn btn-primary"
									ng-click="addSelectedFile('tab5')">Add</button>
							</div>
						</div>

					</fieldset>
				</div>
			</div>

			<div class="row" style="margin-top: 15px;">
				<div class="col-md-12 text-center">
					<div class="form-group button-group">
						<button type="button" class="btn btn-prev"
							ng-click="goToPreviousTab()" ng-show="hasPrevious()">
							Previous</button>

						<button type="button" class="btn btn-success btn-save"
							ng-click="save('tab5',rcaSupportTab5)" ng-if="!isEditTab5">Save</button>

						<button type="button" class="btn btn-success btn-save"
							ng-click="update('tab5',rcaSupportTab5)" ng-if="isEditTab5">Update</button>

						<button type="button" class="btn btn-danger btn-cancel"
							ng-click="cancel()">Cancel</button>

						<button class="btn btn-info" type="button"
							ng-click="reset('tab5')" ng-if="!isEditTab5">
							<i class="fa fa-undo"></i> Reset
						</button>

						<button type="button" class="btn btn-next"
							ng-click="goToNextTab()" ng-show="hasNext()">Next</button>
					</div>
				</div>
			</div>

		</form>
	</div>
</div>