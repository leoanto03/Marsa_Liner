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

.switch {
	position: relative;
	display: inline-block;
	width: 50px;
	height: 26px;
}

.switch input {
	opacity: 0;
	width: 0;
	height: 0;
}

.slider {
	position: absolute;
	cursor: pointer;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-color: #ccc;
	transition: 0.4s;
	border-radius: 34px;
}

.slider::before {
	position: absolute;
	content: attr(data-label);
	height: 20px;
	width: 20px;
	left: 3px;
	bottom: 3px;
	background-color: white;
	color: black;
	font-size: 12px;
	font-weight: bold;
	display: flex;
	align-items: center;
	justify-content: center;
	transition: 0.4s;
	border-radius: 50%;
}

/* Change background when checked */
input:checked+.slider {
	background-color: #2196F3;
}

/* Move knob right when checked */
input:checked+.slider::before {
	transform: translateX(24px);
}

/* Label styling */
.label-left, .label-right {
  position: absolute;
  width: 50%;
  height: 100%;
  text-align: center;
  line-height: 26px;
  font-weight: bold;
  font-size: 13px;
  color: white;
  pointer-events: none;
  transition: opacity 0.3s ease;
  z-index: 1;
}

.label-left {
  left: 0;
  opacity: 1;
}

.label-right {
  right: 0;
  opacity: 0;
}

/* Toggle label visibility */
input:checked + .slider .label-left {
  opacity: 0;
}

input:checked + .slider .label-right {
  opacity: 1;
}

.tooltip-wrapper {
  position: relative;
  display: inline-block;
  margin-left: 8px;
  cursor: pointer;
}

.tooltip-wrapper i {
  color: #007bff;
  font-size: 16px;
}

/* Tooltip box */
.tooltip-wrapper .tooltip-text {
  visibility: hidden;
  width: max-content;
  max-width: 250px;
  background-color: #333;
  color: #fff;
  text-align: left;
  border-radius: 6px;
  padding: 6px 10px;
  position: absolute;
  z-index: 1;
  bottom: 125%; /* position above the icon */
  left: 50%;
  transform: translateX(-50%);
  opacity: 0;
  transition: opacity 0.3s ease;
  white-space: normal;        
  word-wrap: break-word;      
  font-size: 13px;
}

/* Arrow */
.tooltip-wrapper .tooltip-text::after {
  content: '';
  position: absolute;
  top: 100%; /* bottom of tooltip */
  left: 50%;
  margin-left: -5px;
  border-width: 5px;
  border-style: solid;
  border-color: #333 transparent transparent transparent;
}

/* Show on hover */
.tooltip-wrapper:hover .tooltip-text {
  visibility: visible;
  opacity: 1;
}

</style>

<head>
<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
	CKEDITOR.replace('editor1');
</script>
</head>

<div class="panel-body">
	<!-- tab 1 container -->
	<div class="tab1-container" style="margin-bottom: 40px;">
		<form id="tab1Form" style="margin-right: 45px;">

			<div class="row book-widget-row form-horizontal">

				<div class="col-sm-12 col-md-9 col-lg-9">
					<fieldset>
						<br>
						<div class="form-group">
							<label class="col-md-6 control-label">Issue ID <span
								style="color: red;">*</span></label>
							<div class="col-md-5">

								<selectivity list="serviceList"
									property="rcaSupportTab1.issueId" id="issueId" name="issueId"
									attr-placeholder="issueId" ng-model="rcaSupportTab1.issueId"
									validation="required" ng-if="!inputHide"> </selectivity>

								<input type="text" class="form-control input-sm"
									friendly-name="issueId" form-name="tab1Form" name="issueId"
									message-id="issueId" style="text-align: left;" id="issueId"
									ng-model="rcaSupportTab1.issueId" validation="required"
									ng-disabled="true" ng-if="inputHide">

							</div>
							<div class="col-md-1" >
								<label class="switch mb-0" ng-show="!isEditTab1"> <input type="checkbox"
									ng-model="inputHide" ng-change="toggleMode()" /> <span
									class="slider" ng-attr-data-label="{{ inputHide ? 'M' : 'A' }}"></span>
								</label>

								<!-- Info Tooltip -->
								<span class="tooltip-wrapper" ng-show="!isEditTab1"> <i
									class="fa fa-info-circle"></i> <span class="tooltip-text">
										{{ inputHide ? 'M - for system Manual-Generated RCA issues id' :
										'A - for IT Support Ticketing system-generated issue id' }} </span>
							</div>
							
							<div class="col-md-1" >
								<label class="switch mb-0" ng-show="isEditTab1"> <input
									type="checkbox" ng-model="inputHideEdit" disabled /> <span
									class="slider" ng-attr-data-label="{{ inputHideEdit ? 'M' : 'A' }}"></span>
								</label>
								
								<!-- Info Tooltip -->
								<span class="tooltip-wrapper" ng-show="isEditTab1"> <i
									class="fa fa-info-circle"></i> <span class="tooltip-text">
										{{ inputHideEdit ? 'M - for system Manual-Generated RCA issues id' :
										'A - for IT Support Ticketing system-generated issue id' }} </span>
								
							</div>
						</div>

						<div class="form-group">
							<!-- ng-if="!inputHide"-->
							<label class="col-md-6 control-label">Reported By <span
								style="color: red;">*</span></label>
							<div class="col-md-5">

								<selectivity list="employeeMasterList"
									property="rcaSupportTab1.raisedBy" id="raisedBy"
									name="raisedBy" friendly-name="Raised By" form-name="tab1Form"
									ng-model="rcaSupportTab1.raisedBy"
									ng-if="inputHide && !isEditTab1"></selectivity>

								<input type="text" class="form-control input-sm"
									friendly-name="Raised By" form-name="tab1Form" name="raisedBy"
									message-id="raisedBy" style="text-align: left;" id="raisedBy"
									ng-model="rcaSupportTab1.raisedBy" validation="required"
									ng-disabled="true"
									ng-if="isEditTab1 || !inputHide">

							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Date Raised <span
								style="color: red;">*</span></label>
							<div class="col-md-5">

								<ng-bs3-datepicker data-ng-model="rcaSupportTab1.requestDate"
									date-format="DD/MM/YYYY " form-name="tab1Form"
									name="requestDate" id="requestDate" validation="required"
									friendly-name="requestDate" />
							</div>
						</div>

						<div class="form-group" ng-if="!inputHide">
							<label class="col-md-6 control-label">Mail Subject <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									friendly-name="Subject" form-name="tab1Form" name="Subject"
									message-id="Subject" style="text-align: left;" id=subject
									ng-model="rcaSupportTab1.subject" ng-disabled="true"
									validation="required">
							</div>
						</div>

						<div class="form-group" ng-if="inputHide">
							<label class="col-md-6 control-label">Subject <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									friendly-name="Subject" form-name="tab1Form" name="Subject"
									message-id="Subject" style="text-align: left;" id=subject
									ng-model="rcaSupportTab1.subject" validation="required">
							</div>
						</div>

						<div class="form-group" ng-if="!inputHide">
							<label class="col-md-6 control-label">Status <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									friendly-name="status" form-name="tab1Form" name="status"
									message-id="status" style="text-align: left;" id=status
									ng-model="rcaSupportTab1.status" ng-disabled="true"
									validation="required">
							</div>
						</div>

						<div class="form-group" ng-if="inputHide">
							<label class="col-md-6 control-label">Status <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<selectivity list="statusListAgent"
									property="rcaSupportTab1.status" id="status"></selectivity>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Module <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<selectivity list="moduleList" property="rcaSupportTab1.module"
									id="module" name="Module" friendly-name="Module"
									form-name="tab1Form" ng-model="rcaSupportTab1.module"
									validation="required"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-6 control-label">Description <span
								style="color: red;">*</span></label>

							<div class="col-md-6">
								<!-- <textarea data-smart-ck-editor
																class="form-control input-sm" name="description"
																id="description" ng-model="itSupport.description" validation ="required"></textarea> -->
								<div class="btn-toolbar" data-role="editor-option"
									data-target="#editor">
									<textarea cols="100" id="editor1" name="editor1" rows="40"
										data-ng-model="rcaSupportTab1.description"
										data-message-id="description"></textarea>
									<br>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> Assigned to
								Support User <span style="color: red;">*</span>
							</label>

							<div class="col-md-5">
								<selectivity list="supportTeamUserList"
									property="rcaSupportTab1.assignedToSupportTeam"
									id="assignedToSupportTeam" name="assignedToSupportTeam"
									friendly-name="assignedToSupportTeam" form-name="tab1Form"
									ng-model="rcaSupportTab1.assignedToSupportTeam"
									property="rcaSupportTab1.assignedToSupportTeam"></selectivity>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Remarks </label>
							<div class="col-md-5">
								<!-- ng-if="!edit" -->
								<textarea type="text" class="form-control input-sm" s
									form-name="tab1Form"
									class="custom-scroll width_250 resize-none" rows="2"
									ng-model="rcaSupportTab1.remarks "></textarea>
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label">Attachment</label>
							<div class="col-md-4">
								<!-- <input type="file" class="form-control" name="requestFileUpload"
									id="requestFileUpload" ng-model="selectedFile"
									onchange="angular.element(this).scope().uploadFile(this, 'tab1')"
									multiple /> -->
								<input type="file" class="form-control"
									onchange="angular.element(this).scope().uploadFile(this, 'tab1')"
									multiple />

								<!-- Move #attachments inside this div to display below the input -->
								<div ng-repeat="(tIndex1, file) in rcaSupportTab1.tb1_files">
									<a id="tbnewExport1{{tIndex1}}" style="display: none"
										href="/MARSALINER{{file.filePath}}/{{file.fileName}}"
										download="{{file.fileName}}"></a> {{tIndex1+1}} ) <a
										ng-click="downloadNewFile('tbnewExport1'+tIndex1)"
										style="color: green">{{file.fileName}}</a>
									<button ng-click="deleteuploadfiles(tIndex1,'tab1')"
										ng-if="!file.filePath">
										<i class="fa fa-trash"></i>
									</button>
								</div>
							</div>
							<div class="col-md-2">
								<!-- Add button -->
								<!-- <button class="btn btn-primary" type="button"
									ng-click="addSelectedFile('tab1')">Add</button> -->
								<button class="btn btn-primary"
									ng-click="addSelectedFile('tab1')">Add</button>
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
							ng-click="save('tab1',rcaSupportTab1)" ng-if="!isEditTab1">Save</button>

						<button type="button" class="btn btn-success btn-save"
							ng-click="update('tab1',rcaSupportTab1)" ng-if="isEditTab1">Update</button>

						<button type="button" class="btn btn-danger btn-cancel"
							ng-click="cancel()">Cancel</button>

						<button class="btn btn-info" type="button" ng-click="reset('tab1')" ng-if="!isEditTab1">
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