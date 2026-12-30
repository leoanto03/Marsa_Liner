<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp" %>
			<div class="panel-body">

				<div id="addRequestTab" class="tabcontent">
					<div class="request-container" style="margin-bottom: 40px;">
						<form id="request" style="margin-right: 45px;">
							<div class="row book-widget-row form-horizontal">
							<!-- Request By -->
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">Request By</label>
										<div class="col-md-6">
											<selectivity list="userList" property="tariffRequest.requestBy" id="requestBy"
												name="requestBy" ng-model="tariffRequest.requestBy" validation="required" disabled="true">
											</selectivity>
										</div>
									</div>
								</div>
								<!-- Tariff Type -->
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">Tariff Type</label>
										<div class="col-md-6">
											<selectivity list="tariffTypesList" property="tariffRequest.tariffType"
												id="tariffType" name="tariffType" ng-model="tariffRequest.tariffType"
												validation="required"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">Ports</label>
										<div class="col-md-6">
											<!--<selectivity list="portList" property="tariffRequest.ports" id="ports"
												name="ports" ng-model="tariffRequest.ports" validation="required">
											</selectivity>-->
											<select ng-model="tariffRequest.ports" multiple="multiple" id="portsDropdown"
												name="ports"
												ng-options="option.id as option.text for option in portList">
											</select>
										</div>
									</div>
								</div>
								<!-- Request Type -->
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">Request Type</label>
										<div class="col-md-6">
											<selectivity list="requestTypesList" property="tariffRequest.requestType"
												id="requestType" name="requestType" ng-model="tariffRequest.requestType"
												validation="required"></selectivity>
										</div>
									</div>
								</div>
								<!-- Effective Date -->
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">Effective Date</label>
										<div class="col-md-6">
											<ng-bs3-datepicker ng-model="tariffRequest.effectiveDate" date-format="DD/MM/YYYY"
												form-name="requestForm" name="effectiveDate" id="effectiveDate"
												validation="required"
												friendly-name="Effective Date"></ng-bs3-datepicker>
										</div>
									</div>
								</div>
								<div class="col-lg-4">
								 	<div class="form-group">
							        	<label class="col-md-6 control-label">Currency</label>
								         <div class="col-md-6">
								           <selectivity list="currencyList" property="tariffRequest.currency" name="Currency"  
								           		id="currency" ng-model="tariffRequest.currency" validation="required">
								           </selectivity>
							         	</div>
							      	</div>
							    </div>
								<!-- Approved By -->
								<div class="col-lg-4">
									<div class="form-group">
										<label class="col-md-6 control-label">To be Approved By</label>
										<div class="col-md-6">
											<selectivity list="approveUserList" property="tariffRequest.approvedBy" id="approvedBy"
												name="approvedBy" ng-model="tariffRequest.approvedBy" validation="required">
											</selectivity>
										</div>
									</div>
								</div>
							</div>	
							<!-- CKEditor Row (Centered) -->
							<div class="row book-widget-row form-horizontal" style="margin-top: 20px;">
								<div class="col-lg-12">
									<!-- Bootstrap 3 centering using col-lg-offset-3 -->
									<div class="form-group">
										<label class="col-md-2 control-label">Description</label>
										<!-- Textarea for CKEditor -->
										<div class="col-md-10">
											<textarea class="form-control" ng-model="tariffRequest.description"
												name="description" friendly-name="Subject" validation="required"
												id="description"></textarea>
										</div>
									</div>
								</div>
							</div>
							<div class="row book-widget-row form-horizontal" style="margin-top: 20px;">
								<div class="col-lg-6">
									<div class="form-group">
										<label class="col-md-4 control-label">Attachment</label>
										<div class="col-md-6">
											<input type="file" class="form-control" name="requestFileUpload"
												id="requestFileUpload" ng-model="selectedFile"
												onchange="angular.element(this).scope().uploadFile(this)" multiple />
											<!-- Move #attachments inside this div to display below the input -->
											<div id="requestAttachments" class="" ng-repeat="(tIndex1, file) in tariffRequest.files"
												style="margin-top: 2.5px;">
												<a id="tbnewExport1{{tIndex1}}" style="display: none"
													href="/MARSALINER{{file.filePath}}/{{file.fileName}}" download="{{file.fileName}}"></a>
												{{tIndex1+1}} )
												<a ng-click="downloadNewFile('tbnewExport1'+tIndex1)" style="color: green">
													{{file.fileName}}
												</a>
												<span>&nbsp;&nbsp;&nbsp;</span>
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(tIndex1)" data-toggle="tooltip"
													title="Delete file">
													&nbsp;
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
										<div class="col-md-2">
											<button class="btn btn-primary" type="button"
												style="position: relative; left: -25px"
												ng-click="addSelectedFile()">Add</button>
										</div>
									</div>
								</div>
							</div>
							<div class="row" style="margin-top: 15px;">
								<div class="col-md-12 text-center">
									<div class="form-group">
										<button class="btn btn-success" ng-click="saveRequest()">
											Save </button>
										<button class="btn btn-success" ng-click="submitRequest()">
											Submit </button>
										<button class="btn btn-danger" ng-click="cancel()">
											Cancel </button>
									</div>
								</div>
							</div>
						</form>
					</div>
				</div>

			</div>
	</div>
</div>
<script>
	// Replace the textarea with CKEditor
	CKEDITOR.replace('description');

</script>