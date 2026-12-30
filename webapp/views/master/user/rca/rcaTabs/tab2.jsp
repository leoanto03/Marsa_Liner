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
	CKEDITOR.replace('editor2');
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
							<label class="col-md-6 control-label">Problem Statement<span
								style="color: red;">*</span></label>

							<div class="col-md-6">
								<!-- <textarea data-smart-ck-editor
																class="form-control input-sm" name="description"
																id="description" ng-model="itSupport.description" validation ="required"></textarea> -->
								<div class="btn-toolbar" data-role="editor-option"
									data-target="#editor">
									<textarea cols="100" id="editor2" name="editor2" rows="40"
										data-ng-model="rcaSupportTab2.description"
										data-message-id="description"></textarea>
									<br>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Impact<span
								style="color: red;">*</span>
							</label>

							<div class="col-md-5 " style="margin-top: 5px;">
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="L" checked="checked"
										property="rcaSupportTab2.impactFlag" name="L"
										data-ng-model="rcaSupportTab2.impactFlag" value="L"> <i></i>Low
									</label>
								</div>

								<div class="radio  radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="M"
										data-ng-model="rcaSupportTab2.impactFlag" value="M"
										property="rcaSupportTab2.impactFlag" checked="checked"
										name="M"> <i></i>Medium
									</label>
								</div>

								<div class="radio  radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="H"
										data-ng-model="rcaSupportTab2.impactFlag" value="H"
										property="rcaSupportTab2.impactFlag" checked="checked"
										name="H"> <i></i>High
									</label>
								</div>
							</div>

						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Attachment</label>
							<div class="col-md-4">
								<input type="file" class="form-control"
									onchange="angular.element(this).scope().uploadFile(this, 'tab2')"
									multiple />
								<div ng-repeat="(tIndex1, file) in rcaSupportTab2.tb2_files">
									<a id="tbnewExport2{{tIndex1}}" style="display: none"
										href="/MARSALINER{{file.filePath}}/{{file.fileName}}"
										download="{{file.fileName}}"></a> {{tIndex1+1}} ) <a
										ng-click="downloadNewFile('tbnewExport2'+tIndex1)"
										style="color: green">{{file.fileName}}</a>
									<button ng-click="deleteuploadfiles(tIndex1,'tab2')" ng-if = "!file.filePath">
										<i class="fa fa-trash"></i>
									</button>
								</div>
							</div>
							<div class="col-md-2">
								<button class="btn btn-primary"
									ng-click="addSelectedFile('tab2')">Add</button>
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
							ng-click="save('tab2',rcaSupportTab2)" ng-if="!isEditTab2">Save</button>
							
						<button type="button" class="btn btn-success btn-save"
							ng-click="update('tab2',rcaSupportTab2)" ng-if="isEditTab2">Update</button>

						<button type="button" class="btn btn-danger btn-cancel"
							ng-click="cancel()">Cancel</button>
						
						<button class="btn btn-info" type="button" ng-click="reset('tab2')" ng-if="!isEditTab2">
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