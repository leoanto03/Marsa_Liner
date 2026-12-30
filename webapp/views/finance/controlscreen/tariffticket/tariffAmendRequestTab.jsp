<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
<script src="js/app/general/directives/smartCkEditor.js"></script>
<style>
	.ngdialog.ngdialog-theme-default .ngdialog-content {
		width: 800px;
	}
	
	.discussion-btn-container {
	    white-space: nowrap; /* Prevent wrapping */
	    display: flex; /* Arrange buttons inline */
	    justify-content: flex-start; /* Align buttons to the left */
	    gap: 5px; /* Add spacing between buttons */
	}
</style>
<div class="panel-body">
	<!-- Response container -->
	<div class="response-container" style="margin-bottom: 40px;"
		ng-if="tariffRequest.status == 'APPROVED' || tariffRequest.status == 'AMENDED'">
		<form id="response" style="margin-right: 45px;">
			<div class="row book-widget-row form-horizontal">
				<!-- Response By -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Response By</label>
						<div class="col-md-6">
							<selectivity list="responseUserList" property="tariffResponse.responseBy" id="responseBy"
								name="responseBy" ng-model="tariffResponse.responseBy" validation="required" disabled="disableResponseTab">
							</selectivity>
						</div>
					</div>
				</div>
				<!-- Deployment need -->
				<div class="col-lg-4" ng-style="{'margin-top' : tariffResponse.status == 'AMENDED' ? '-1px' : '-2px'}">
					<div class="form-group">
						<label class="col-md-6 control-label"> Deployment Need </label>
						<div class="col-md-5" style="margin-top: 10px">
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.deploymentNeed" ng-value="true" id="deploymentNeed"
										name="deploymentNeed" ng-disabled="disableResponseTab"/> <i></i> Yes
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.deploymentNeed" ng-value="false" id="deploymentNotNeed"
										name="deploymentNotNeed" ng-disabled="disableResponseTab"/> <i></i>
									No
								</label>
							</div>
						</div>
					</div>
				</div>
				<!-- Changes Type -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Changes Level</label>
						<div class="col-md-6">
							<select ng-model="tariffResponse.changesLevel" multiple="multiple" id="changesLevelDropdown"
								name="changesLevel"
								ng-options="option.id as option.text for option in changesLevelList" disabled="disableResponseTab">
							</select>
						</div>
					</div>
				</div>
				<!-- Interim Count -->
				<div class="col-lg-4">
					<div class="form-group">
						<label class="col-md-6 control-label">Interim Count</label>
						<div class="col-md-6">
							<selectivity list="interimCountList" property="tariffResponse.interimCount"
								id="interimCount" name="interimCount" ng-model="tariffResponse.interimCount"
								validation="required" disabled="disableResponseTab"></selectivity>
						</div>
					</div>
				</div>
				<!-- Skype / Call Discussion Available  -->
				<div class="col-lg-4" style="margin-top: -1px">
					<div class="form-group">
						<label class="col-md-6 control-label"> Skype / Call Discussion </label>
						<div class="col-md-4" style="margin-top: 10px">
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.skypeOrCallDiscussionAvailable" ng-value="true"
										id="skypeOrCallDiscussionAvailable" name="skypeOrCallDiscussionAvailable" ng-disabled="disableResponseTab"/>
									<i></i> Yes
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.skypeOrCallDiscussionAvailable" ng-value="false"
										id="skypeOrCallDiscussionNotAvailable" name="skypeOrCallDiscussionNotAvailable" ng-disabled="disableResponseTab"/>
								   <i></i> No
								</label>
							</div>
						</div>
						<div class="col-md-2 discussion-btn-container" style="margin-top: 10px; margin-left: -50px;" ng-show="tariffResponse.skypeOrCallDiscussionAvailable">
							<button class="btn btn-primary btn-xs btn-circle" data-toggle="tooltip" title="View Discussions" ng-click="showDiscussionsHistory()"><i class="fa fa-eye"></i></button>
							<button class="btn btn-primary btn-xs btn-circle" data-toggle="tooltip" title="Add Discussion" ng-click="showAddDiscussion()" ng-if="tariffResponse.status != 'AMENDED'"><i class="fa fa-plus"></i></button>
						</div>
					</div>
				</div>
				<!-- Request Date -->
				<div class="col-lg-4" style="margin-top: 2px;">
					<div class="form-group">
						<label class="col-md-6 control-label"> Other Modules Change </label>
						<div class="col-md-5" style="margin-top: 10px">
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.otherModuleChangesAvailable" ng-value="true"
										id="otherModuleChangesAvailable" name="otherModuleChangesAvailable" ng-disabled="disableResponseTab"/> <i></i>
									Yes
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.otherModuleChangesAvailable" ng-value="false"
										id="otherModuleChangesNotAvailable" name="otherModuleChangesNotAvailable" ng-disabled="disableResponseTab"/>
									<i></i> No
								</label>
							</div>
						</div>
					</div>
				</div>
				<div class="col-lg-4" ng-show="tariffResponse.otherModuleChangesAvailable">
					<div class="form-group">
						<label class="col-md-6 control-label">Select Module</label>
						<div class="col-md-6">
							<!--<selectivity list="moduleList" property="" id="otherModule{{$index}}" name="otherModule{{$index}}"
								ng-model="request.otherModules" validation="required"></selectivity>-->
							<select ng-model="tariffResponse.modules" multiple="multiple" id="otherModulesDropdown"
								name="otherModulesDropdown"
								ng-options="option.id as option.text for option in moduleList" disabled="disableResponseTab">
							</select>
						</div>
					</div>
				</div>
				<!-- More than One Currency Calculation  -->
				<div class="col-lg-4" ng-style="{'margin-top' : tariffResponse.status == 'AMENDED' ? '3px' : '-2px'}">
					<div class="form-group">
						<label class="col-md-6 control-label"> More than One Currency </label>
						<div class="col-md-5">
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.moreThanOneCurrencyCalculation" ng-value="true"
										id="moreThanOneCurrencyCalculationAvailable"
										name="moreThanOneCurrencyCalculationAvailable" ng-disabled="disableResponseTab"/> <i></i> Yes
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio" class="radiobox style-0"
										ng-model="tariffResponse.moreThanOneCurrencyCalculation" ng-value="false"
										id="moreThanOneCurrencyCalculationNotAvailable"
										name="moreThanOneCurrencyCalculationNotAvailable" ng-disabled="disableResponseTab"/> <i></i> No
								</label>
							</div>
						</div>
					</div>
				</div>
				<!-- Currencies -->
				<div class="col-lg-4" ng-show="tariffResponse.moreThanOneCurrencyCalculation">
					<div class="form-group">
						<label class="col-md-6 control-label">Currencies</label>
						<div class="col-md-6">
							<select ng-model="tariffResponse.currencies" multiple="multiple" id="currencyDropdown"
								name="currencies" ng-options="option.id as option.text for option in currencyList" disabled="disableResponseTab">
							</select>
						</div>
					</div>
				</div>
				<!-- Completion Date -->
				<div class="col-lg-4" ng-if="tariffResponse.status == 'AMENDED'">
					<div class="form-group">
						<label class="col-md-6 control-label">Completion Date</label>
						<div class="col-md-6">
							<ng-bs3-datepicker ng-model="tariffResponse.amendmentDate" date-format="DD/MM/YYYY"
								form-name="responseForm" name="completionDate" id="completionDate" validation="required"
								friendly-name="completion Date" disabled="true"></ng-bs3-datepicker>
						</div>
					</div>
				</div>
				<!-- Comments -->
				<div class="col-lg-12">
					<div class="form-group">
						<label class="col-md-2 control-label"><b style="color: #0f766e;">Comment / Remarks</b></label>
						<div class="col-md-10">
							<textarea class="form-control" ng-model="tariffResponse.remarks" id="remarks" name="remarks"
								validation="required" ng-disabled="disableResponseTab" rows="4" placeholder="Support Team Remarks.."></textarea>
						</div>
					</div>
				</div>
			</div>
			<hr ng-if="tariffResponse.changesLevel.length > 0">
			<div class="row book-widget-row form-horizontal" ng-if="tariffResponse.changesLevel.length > 0">
				<div class="col-lg-12" style="margin-bottom: 15px; margin-left: 30px;">
					<button class="btn btn-default col-sm-12 col-md-12 col-lg-12" style="background-color: #ededed;" ng-click="toggleChangesDescription()">Changes Description</button>
				</div>
				
				<div class="row" ng-if="showChangesDescription">
					<!-- Table Changes -->
					<div class="col-lg-12" ng-if="tariffResponse.changesLevel.includes('TABLE')">
						<div class="form-group">
							<label class="col-md-2 control-label">Table Changes</label>
							<div class="col-md-10">
								<textarea class="form-control" ng-model="tariffResponse.tableChanges" id="tableChanges"
									name="tableChanges" validation="required" ng-disabled="disableResponseTab" rows="4" placeholder="Table changes description.."></textarea>
							</div>
						</div>
					</div>
					<!-- Function Changes -->
					<div class="col-lg-12" ng-if="tariffResponse.changesLevel.includes('FUNCTION')">
						<div class="form-group">
							<label class="col-md-2 control-label">Function Changes</label>
							<div class="col-md-10">
								<textarea class="form-control" ng-model="tariffResponse.functionChanges" id="functionChanges" 
								name="functionChanges" validation="required" ng-disabled="disableResponseTab" rows="4" placeholder="Function changes description.."></textarea>
							</div>
						</div>
					</div>
					<!-- View Changes -->
					<div class="col-lg-12" ng-if="tariffResponse.changesLevel.includes('VIEW')">
						<div class="form-group">
							<label class="col-md-2 control-label">View Changes</label>
							<div class="col-md-10">
								<textarea class="form-control" ng-model="tariffResponse.viewChanges" id="viewChanges"
									name="viewChanges" validation="required" ng-disabled="disableResponseTab" rows="4" placeholder="View changes description.."></textarea>
							</div>
						</div>
					</div>
					<!-- Code Changes -->
					<div class="col-lg-12" ng-if="tariffResponse.changesLevel.includes('CODE')">
						<div class="form-group">
							<label class="col-md-2 control-label">Code Changes</label>
							<div class="col-md-10">
								<textarea class="form-control" ng-model="tariffResponse.codeChanges" id="codeChanges"
									name="codeChanges" validation="required" ng-disabled="disableResponseTab" rows="4" placeholder="Code changes description.."></textarea>
							</div>
						</div>
					</div>
				</div>
			</div>
			<hr>
			<div class="row book-widget-row form-horizontal" style="margin-top: 20px;">
				<div class="col-lg-6">
					<div class="form-group">
						<label class="col-md-4 control-label">Attachment</label>
						<div class="col-md-6">
							<input type="file" class="form-control" name="responseFileUpload" id="responseFileUpload"
								ng-model="selectedFile" onchange="angular.element(this).scope().uploadFile(this)"
								multiple />
							<!-- Move #attachments inside this div to display below the input -->
							<div id="responseAttachments" class="" ng-repeat="(tIndex1, file) in tariffResponse.files"
								style="margin-top: 2.5px;">
								<a id="responseFile{{tIndex1}}" style="display: none"
									href="filePath/TARIFF_TICKETS/{{tariffRequest.tariffTicketNo}}/RESPONSE/{{file.fileName}}" download="{{file.fileName}}"></a>
								{{tIndex1+1}} )
								<a ng-click="downloadNewFile('responseFile'+tIndex1)" style="color: green">
									{{file.fileName}}
								</a>
							</div>
						</div>
						<div class="col-md-2">
							<button class="btn btn-primary" type="button" style="position: relative; left: -25px"
								ng-click="addSelectedFile(tariffResponse)">Add</button>
						</div>
					</div>
				</div>
			</div>
			<div class="row" style="margin-top: 15px;">
				<div class="col-md-12 text-center">
					<div class="form-group">
						<button class="btn btn-success" ng-click="saveResponse()"
							ng-if="tariffResponse.status == 'PENDING'">
							Save </button>
						<button class="btn btn-success" ng-click="updateResponse()"
							ng-if="tariffResponse.status == 'SAVED'">
							Update </button>
						<button class="btn btn-success" ng-click="amendResponse()"
							ng-if="tariffResponse.status == 'PENDING' || tariffResponse.status == 'SAVED'">
							Amend </button>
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
</script>
<script type="text/ng-template" id="skype_call_discussions_history_popup">

    <div class="wrapper-md">
        <div class="panel-body padding-0">
            <div class="row">
                <div class="col-sm-12 col-md-12 col-lg-12">
                    <table class="table table-striped table-hover dataTable no-footer">
                        <thead class="dataTables-Main-Head">
                            <tr>
                                <th colspan="4" class="text-center">Discussion History</th>
                            </tr>
                            <tr>
                                <th class="text-center">Skype / Call</th>
                                <th class="text-center">Discussion By</th>
                                <th class="text-center">Discussion Date</th>
                                <th class="text-center">Content</th>
                            </tr>
                        </thead>
                        <tbody class="dataTables-Main-Body">
                            <tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'" ng-repeat="discussion in tariffResponse.discussions" style="padding-top: 10px;">
                                <td align="center" style="padding-top: 10px; vertical-align: middle;">{{discussion.discussedIn}}</td>
                                <td align="center" style="padding-top: 10px; vertical-align: middle; width: 180px;"><div style="display: inline-block; text-align: left;"><b>From :</b> {{discussion.from}}<br><b>To&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:</b> {{discussion.to}}</div></td>
                                <td align="center" style="padding-top: 10px; vertical-align: middle;">{{discussion.discussionDate}}</td>
                                <td align="center" style="padding-top: 10px; vertical-align: middle;">{{discussion.content}}</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <div class="col-sm-12 col-md-12 col-lg-12">
                    <div class="form-actions m-b-none">
                        <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</script>
<script type="text/ng-template" id="skype_call_discussion_add_popup">

	<div class="wrapper-md">
	    <div class="panel-body padding-0">
	        <div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
				    <table class="table table-striped dataTable no-footer">
				        <thead>
				            <tr>
				                <th colspan="4" class="text-center"><h4 style="color: white;">Add Discussion</h4></th>
				            </tr>
				        </thead>
						<tbody class="dataTables-Main-Body">
						    <!-- Row 1 -->
						    <tr>
						        <td class="col-lg-12">
						            <div class="row">
						                <div class="col-lg-5">
						                    <div class="form-group">
						                        <label class="col-md-3 control-label"><b>Skype/Call</b></label>
						                        <div class="col-md-9">
						                            <selectivity list="discussionList" property="discussionObj.discussedIn" id="discussedIn"
						                                name="discussedIn" ng-model="discussionObj.discussedIn" validation="required" disabled>
						                            </selectivity>
						                        </div>
						                    </div>
						                </div>
						                <div class="col-lg-2"></div>
						                <div class="col-lg-5">
						                    <div class="form-group">
						                        <label class="col-md-3 control-label"><b>Date</b></label>
						                        <div class="col-md-9">
						                            <ng-bs3-datepicker ng-model="discussionObj.discussionDate" date-format="DD/MM/YYYY"
						                                form-name="responseForm" name="discussionDate" id="discussionDate" validation="required"
						                                friendly-name="Discussion Date"></ng-bs3-datepicker>
						                        </div>
						                    </div>
						                </div>
						            </div>
						        </td>
						    </tr>

						    <!-- Row 2 -->
						    <tr>
						        <td class="col-lg-12">
						            <div class="row">
						                <div class="col-lg-5">
						                    <div class="form-group">
						                        <label class="col-md-3 control-label"><b>From</b></label>
						                        <div class="col-md-9">
						                            <selectivity list="discussionFromUserList" property="discussionObj.from" id="from"
						                                name="from" ng-model="discussionObj.from" validation="required" disabled>
						                            </selectivity>
						                        </div>
						                    </div>
						                </div>
						                <div class="col-lg-2 text-center">
						                    <i class="fa fa-exchange" ng-click="exchangeDiscussionUsersList()" style="cursor: pointer;"></i>
						                </div>
						                <div class="col-lg-5">
						                    <div class="form-group">
						                        <label class="col-md-3 control-label"><b>To</b></label>
						                        <div class="col-md-9">
						                            <selectivity list="discussionToUserList" property="discussionObj.to" id="to"
						                                name="to" ng-model="discussionObj.to" validation="required" disabled>
						                            </selectivity>
						                        </div>
						                    </div>
						                </div>
						            </div>
						        </td>
						    </tr>

						    <!-- Row 3 -->
						    <tr>
						        <td class="col-lg-12">
						            <div class="row">
						                <div class="col-lg-12">
						                    <div class="form-group">
						                        <label class="col-md-2 control-label"><b>Content</b></label>
						                        <div class="col-md-10">
						                            <textarea class="form-control" ng-model="discussionObj.content" id="discussionContent"
						                                name="discussionContent" validation="required"></textarea>
						                        </div>
						                    </div>
						                </div>
						            </div>
						        </td>
						    </tr>
						</tbody>

				    </table>
				</div>
	            <div class="col-sm-12 col-md-12 col-lg-12">
	                <div class="form-actions m-b-none">
						<button class="btn btn-success" ng-click="addDiscussion()">Save Discussion</button>
	                    <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
	                </div>
	            </div>
	        </div>
	    </div>
	</div>
</script>
