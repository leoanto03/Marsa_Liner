<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>

<div class="panel-body">
	<!-- Request container -->
	<div class="request-container" style="margin-bottom: 40px;">
		<form id="request" style="margin-right: 45px;">
			<div class="row book-widget-row form-horizontal">
				<!-- Request By -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Request By</label>
						<div class="col-md-6">
							<selectivity list="userList" property="tariffRequest.requestBy" id="requestBy"
								name="requestBy" ng-model="tariffRequest.requestBy" validation="required" disabled="disableRequestTab">
							</selectivity>
						</div>
					</div>
				</div>
				<!-- Request Date -->
				<div class="col-lg-4" ng-if="tariffRequest.status != 'PENDING' && tariffRequest.status != 'SAVED'">
					<div class="form-group">
						<label class="col-md-6 control-label">Request Date</label>
						<div class="col-md-6">
							<ng-bs3-datepicker ng-model="tariffRequest.requestDate" date-format="DD/MM/YYYY"
								form-name="requestForm" name="requestDate" id="requestDate"
								validation="required" friendly-name="Request Date" disabled="true"></ng-bs3-datepicker>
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
								validation="required" disabled="disableRequestTab"></selectivity>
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
								ng-options="option.id as option.text for option in portList" disabled="disableRequestTab">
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
								validation="required" disabled="disableRequestTab"></selectivity>
						</div>
					</div>
				</div>
				<!-- Request Date -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Effective Date</label>
						<div class="col-md-6">
							<ng-bs3-datepicker ng-model="tariffRequest.effectiveDate" date-format="DD/MM/YYYY"
								form-name="requestForm" name="effectiveDate" id="effectiveDate"
								validation="required" friendly-name="Effective Date" ng-disabled="disableRequestTab"></ng-bs3-datepicker>
						</div>
					</div>
				</div>
				<!-- Currency -->				
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Currency</label>
				        <div class="col-md-6">
				         <selectivity list="currencyList" property="tariffRequest.currency" name="Currency"  
				         	id="currency" ng-model="tariffRequest.currency" validation="required" disabled="disableRequestTab">
				         </selectivity>
			     	 	</div>
					</div>
			    </div>
				<!-- Approved By -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label"
							ng-if="tariffRequest.status == 'PENDING' || tariffRequest.status == 'SAVED' || tariffRequest.status == 'SUBMITTED'">To
							be Approved By</label>
						<label class="col-md-6 control-label"
							ng-if="tariffRequest.status == 'APPROVED' || tariffRequest.status == 'AMENDED'">Approved By</label>
						<div class="col-md-6">
							<selectivity list="approveUserList" property="tariffRequest.approvedBy" id="approvedBy"
								name="approvedBy" ng-model="tariffRequest.approvedBy" validation="required" disabled="disableRequestTab">
							</selectivity>
						</div>
					</div>
				</div>
				<!-- Approved Date -->
				<div class="col-lg-4" ng-show="tariffRequest.status == 'APPROVED' || tariffRequest.status == 'AMENDED'">
					<div class="form-group">
						<label class="col-md-6 control-label">Approved Date</label>
						<div class="col-md-6">
							<ng-bs3-datepicker ng-model="tariffRequest.approvedDate" date-format="DD/MM/YYYY"
								form-name="requestForm" name="approvedDate" id="approvedDate"
								validation="required" friendly-name="Approved Date" disabled="true"></ng-bs3-datepicker>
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
								name="requestDescription" friendly-name="Subject" validation="required"
								id="requestDescription" ng-disabled="disableRequestTab"
								></textarea>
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
								<a id="requestFile{{tIndex1}}" style="display: none"
									href="filePath/TARIFF_TICKETS/{{tariffRequest.tariffTicketNo}}/REQUEST/{{file.fileName}}" download="{{file.fileName}}"></a>
								{{tIndex1+1}} )
								<a ng-click="downloadNewFile('requestFile'+tIndex1)" style="color: green">
									{{file.fileName}}
								</a>
								<span>&nbsp;&nbsp;&nbsp;</span>
								<button ng-if="tariffRequest.status == 'SAVED'" class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(tIndex1)" data-toggle="tooltip"
									title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>
						</div>
						<div class="col-md-2">
							<button class="btn btn-primary" type="button" style="position: relative; left: -25px"
								ng-click="addSelectedFile(tariffRequest)">Add</button>
						</div>
					</div>
				</div>
			</div>
			
			<!-- APPROVER & SUPPORT REMARKS ROW -->
			
			<div class="row book-widget-row form-horizontal" style="margin-top: 15px">
				
				<!-- Approver Remarks -->
				<div class="col-lg-6 text-center" ng-if="tariffRequest.status != 'SAVED'">
					<security:authorize access="hasRole('${form_code}_${approve}')">
						<div class="form-group">
							<label class="col-md-4 control-label">Approver Remarks</label>
							<!-- Textarea for CKEditor -->
							<div class="col-md-8">
								<textarea class="form-control" ng-model="tariffRequest.approverRemarks"
									name="approverRemarks" friendly-name="approverRemarks" validation="required"
									id="approverRemarks" rows="6" style="border: 2px solid #cbcbcb;" ng-disabled="tariffRequest.status == 'APPROVED' || tariffRequest.status == 'AMENDED'"></textarea>
							</div>
						</div>
					</security:authorize>
				</div>
				
			</div>
			
			<div class="row book-widget-row form-horizontal" style="margin-top: 15px">
				
				<!-- Support Remarks -->
				<div class="col-lg-6 text-center" ng-if="tariffRequest.status == 'AMENDED'">
					<security:authorize access="hasRole('${form_code}_${advice}')">
						<div class="form-group">
							<label class="col-md-4 control-label">Support Remarks</label>
							<!-- Textarea for CKEditor -->
							<div class="col-md-8">
								<textarea class="form-control" ng-model="tariffResponse.remarks"
									name="supportRemarks" friendly-name="supportRemarks" validation="required"
									id="supportRemarks" rows="6" style="border: 2px solid #cbcbcb;" ng-disabled="true"></textarea>
							</div>
						</div>
					</security:authorize>
				</div>
								
			</div>
			
			<!------------------------------------>
			
			<div class="row" style="margin-top: 20px;">
				<div class="col-md-12 text-center">
					<div class="form-group">
						<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-success" ng-click="saveRequest()"
								ng-if="tariffRequest.status == 'PENDING'">
								Save </button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-success" ng-click="updateRequest()"
								ng-if="tariffRequest.status == 'SAVED'">
								Update </button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-success" ng-click="submitRequest()"
								ng-if="tariffRequest.status == 'PENDING' || tariffRequest.status == 'SAVED'">
								Submit </button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${approve}')">
							<button class="btn btn-success" ng-click="approveRequest()"
								ng-if="tariffRequest.status == 'SUBMITTED' && userId == tariffRequest.approvedBy">
								Approve </button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${advice}')">
							<button class="btn btn-success" ng-click="addResponse()"
								ng-if="tariffRequest.status == 'APPROVED' && userId == 'M001'">
								Amend Request</button>
						</security:authorize>
						<button class="btn btn-danger" ng-click="cancel()">
							Cancel </button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>
<!-- CKEditor script should come at the end -->
<script>
	// Replace the textarea with CKEditor
</script>