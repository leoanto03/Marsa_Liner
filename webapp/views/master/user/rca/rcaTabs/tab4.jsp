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
</style>

<head>
<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
	CKEDITOR.replace('editor4');
</script>
</head>

<div class="panel-body">
	<div class="tab1-container" style="margin-bottom: 40px;">
		<form id="tab1Form" style="margin-right: 45px;">
			<div class="row book-widget-row form-horizontal">
				<div class="col-sm-12 col-md-9 col-lg-9">
					<fieldset>
						<br>
						<div class="form-group">
							<label class="col-md-6 control-label">Fix Implemented<span
								style="color: red;">*</span></label>
							<div class="col-md-6">
								<div class="btn-toolbar" data-role="editor-option"
									data-target="#editor">
									<textarea cols="100" id="editor4" name="editor4" rows="40"
										data-ng-model="rcaSupportTab4.fixImplemented"
										data-message-id="fixImplemented"></textarea>
									<br>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Changes Level</label>
							<div class="col-md-5">
								<select ng-model="rcaSupportTab4.changesLevel"
									multiple="multiple" id="changesLevelDropdown"
									name="changesLevel"
									ng-options="option.id as option.text for option in changesLevelList">
								</select>
							</div>
						</div>

						<div ng-if="rcaSupportTab4.changesLevel.length > 0">
							<div class="form-group">
								<div class="col-md-6 control-label"></div>
								<div class="col-md-5">
									<button class="btn btn-default col-sm-12 col-md-12 col-lg-12"
										style="background-color: #ededed;"
										ng-click="toggleChangesDescription()">Changes
										Description</button>
								</div>
							</div>


							<div class="row" ng-if="showChangesDescription">

								<div class="col-lg-12"
									ng-if="rcaSupportTab4.changesLevel.includes('TABLE')">
									<div class="form-group">
										<label class="col-md-6 control-label">Table Changes</label>
										<div class="col-md-5">
											<textarea class="form-control"
												ng-model="rcaSupportTab4.tableChanges" id="tableChanges"
												name="tableChanges" validation="required"
												ng-disabled="disableResponseTab" rows="4"
												placeholder="Table changes description.."></textarea>
										</div>
									</div>
								</div>

								<div class="col-lg-12"
									ng-if="rcaSupportTab4.changesLevel.includes('FUNCTION')">
									<div class="form-group">
										<label class="col-md-6 control-label">Function Changes</label>
										<div class="col-md-5">
											<textarea class="form-control"
												ng-model="rcaSupportTab4.functionChanges"
												id="functionChanges" name="functionChanges"
												validation="required" ng-disabled="disableResponseTab"
												rows="4" placeholder="Function changes description.."></textarea>
										</div>
									</div>
								</div>

								<div class="col-lg-12"
									ng-if="rcaSupportTab4.changesLevel.includes('VIEW')">
									<div class="form-group">
										<label class="col-md-6 control-label">View Changes</label>
										<div class="col-md-5">
											<textarea class="form-control"
												ng-model="rcaSupportTab4.viewChanges" id="viewChanges"
												name="viewChanges" validation="required"
												ng-disabled="disableResponseTab" rows="4"
												placeholder="View changes description.."></textarea>
										</div>
									</div>
								</div>

								<div class="col-lg-12"
									ng-if="rcaSupportTab4.changesLevel.includes('CODE')">
									<div class="form-group">
										<label class="col-md-6 control-label">Code Changes</label>
										<div class="col-md-5">
											<textarea class="form-control"
												ng-model="rcaSupportTab4.codeChanges" id="codeChanges"
												name="codeChanges" validation="required"
												ng-disabled="disableResponseTab" rows="4"
												placeholder="Code changes description.."></textarea>
										</div>
									</div>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Timeline to Completion<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<ng-bs3-datepicker data-ng-model="rcaSupportTab4.targetComDate"
									date-format="DD/MM/YYYY " name="targetComDate"
									id="targetComDate" friendly-name="targetComDate" />
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Attachment</label>
							<div class="col-md-4">
								<input type="file" class="form-control"
									onchange="angular.element(this).scope().uploadFile(this, 'tab4')"
									multiple />
								<div ng-repeat="(tIndex1, file) in rcaSupportTab4.tb4_files">
									<a id="tbnewExport4{{tIndex1}}" style="display: none"
										href="/MARSALINER{{file.filePath}}/{{file.fileName}}"
										download="{{file.fileName}}"></a> {{tIndex1+1}} ) <a
										ng-click="downloadNewFile('tbnewExport4'+tIndex1)"
										style="color: green">{{file.fileName}}</a>
									<button ng-click="deleteuploadfiles(tIndex1,'tab4')" ng-if = "!file.filePath">
										<i class="fa fa-trash"></i>
									</button>
								</div>
							</div>
							<div class="col-md-2">
								<button class="btn btn-primary"
									ng-click="addSelectedFile('tab4')">Add</button>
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
							ng-click="save('tab4',rcaSupportTab4)" ng-if="!isEditTab4">Save</button>
							
						<button type="button" class="btn btn-success btn-save"
							ng-click="update('tab4',rcaSupportTab4)" ng-if="isEditTab4">Update</button>

						<button type="button" class="btn btn-danger btn-cancel"
							ng-click="cancel()">Cancel</button>
						
						<button class="btn btn-info" type="button" ng-click="reset('tab4')" ng-if="!isEditTab4">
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