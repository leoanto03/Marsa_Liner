<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" role="form" novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel </label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.vesselCode"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage </label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.voyageCode"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Port Code </label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.portCode"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Expense Type </label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.expenseCode"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Currency</label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.currencyCode"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Exchange Rate</label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.exchangeRate"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Expense Amount
										(Local)</label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.tcAmount"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Expense Amount
										(USD) </label>
									<div class="col-md-5">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.bcAmount"></label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Attached Files </label>
									<div class="col-md-10"
										ng-repeat="($index,filelist) in miscellaneousApprove.fileList" style="padding-left: 33%;">
										<a id="tbnewExport{{$index}}" style="display: none"
											href="miscApprovePath/{{miscellaneousApprove.miscNo}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a> {{$index+1}} ) <a
											href="miscApprovePath/{{miscellaneousApprove.miscNo}}/{{filelist.filename}}"
											download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

									</div>
								</div>
								<div class="form-group"
									ng-if="userDetails.userId =='M001' || userDetails.userId =='E070' || userDetails.userId =='E086' || userDetails.userId =='E585' || userDetails.userId =='E985' || userDetails.userId =='E046'">
									<label class="control-label col-md-4">Remarks (First
										Level)<span style="color: red;">*</span>
									</label>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.firstLevelStatus=='Approved' || miscellaneousApprove.firstLevelRejectStatus=='Rejected'">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.firstLevelReview"></label>
									</div>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.firstLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected'">
										<textarea data-ng-model="miscellaneousApprove.review"
											id="review" name="review"
											class="form-control custom-scroll width_100 textareath"
											rows="4" maxlength="800" friendly-name="Review">
			            </textarea>
									</div>
								</div>
								<!-- <div class="form-group"
									ng-if="userDetails.userId =='M001' || userDetails.userId =='E367' || userDetails.userId =='E868' || userDetails.userId =='E1134' || userDetails.userId =='E403'">
									<label class="control-label col-md-4">Comments (First
										Level)<span style="color: red;">*</span>
									</label>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.firstLevelStatus=='Approved' || miscellaneousApprove.firstLevelRejectStatus=='Rejected'">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.firstLevelCommand"></label>
									</div>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.firstLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected'">
										<textarea data-ng-model="miscellaneousApprove.command"
											id="command" name="command"
											class="form-control custom-scroll width_100 textareath"
											rows="4" maxlength="800" friendly-name="Commands">
			            </textarea>
									</div>
								</div> -->
								<div class="form-group"
									ng-if="(userDetails.userId =='M001' || userDetails.userId =='E1134' || userDetails.userId =='E403' || userDetails.userId =='E046' 
									|| userDetails.userId =='E367' || userDetails.userId =='E1137' || userDetails.userId =='E414' || userDetails.userId =='E868'
									|| userDetails.userId =='E1309' || userDetails.userId =='E1427') && (miscellaneousApprove.firstLevelStatus=='Approved')">
									<label class="control-label col-md-4">Remarks (Second
										Level)<span style="color: red;">*</span>
									</label>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.secondLevelStatus=='Approved' || miscellaneousApprove.secondLevelRejectStatus=='Rejected'">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.secondLevelReview"></label>
									</div>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.secondLevelRejectStatus!='Rejected'">
										<textarea data-ng-model="miscellaneousApprove.review"
											id="review" name="review"
											class="form-control custom-scroll width_100 textareath"
											rows="4" maxlength="800" friendly-name="Review">
			            </textarea>
									</div>
								</div>
								<!-- <div class="form-group"
									ng-if="(userDetails.userId =='M001' || userDetails.userId =='E1134' || userDetails.userId =='E403') && (miscellaneousApprove.firstLevelStatus=='Approved')">
									<label class="control-label col-md-4">Comments (Second
										Level)<span style="color: red;">*</span>
									</label>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.secondLevelStatus=='Approved' || miscellaneousApprove.secondLevelRejectStatus=='Rejected'">
										<label class="form-label-control"
											ng-bind="miscellaneousApprove.secondLevelCommand"></label>
									</div>
									<div class="col-md-5"
										ng-if="miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.secondLevelRejectStatus!='Rejected'">
										<textarea data-ng-model="miscellaneousApprove.command"
											id="command" name="command"
											class="form-control custom-scroll width_100 textareath"
											rows="4" maxlength="800" friendly-name="Commands">
			            </textarea>
									</div>
								</div> -->
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success"
									ng-if="(miscellaneousApprove.firstLevelStatus!='Approved' && miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected' && miscellaneousApprove.secondLevelRejectStatus!='Rejected') 
									&& (userDetails.userId =='M001' || userDetails.userId =='E070' || userDetails.userId =='E086' || userDetails.userId =='E585' || userDetails.userId =='E985' || userDetails.userId =='E046')"
									type="submit"
									data-ng-click="approveFirstLevel(miscellaneousApprove)"
									style="background-color: blue; border-color: blue;">
									<i class="fa fa-save"></i> First Level Approve
								</button>
								<button class="btn btn-danger"
									ng-if="(miscellaneousApprove.firstLevelStatus!='Approved' && miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected' && miscellaneousApprove.secondLevelRejectStatus!='Rejected') 
									&& (userDetails.userId =='M001' || userDetails.userId =='E070' || userDetails.userId =='E086' || userDetails.userId =='E585' || userDetails.userId =='E985' || userDetails.userId =='E046')"
									type="submit"
									data-ng-click="rejectFirstLevel(miscellaneousApprove)"
									style="background-color: grey; border-color: blue;">
									<i class="fa fa-save"></i> First Level Reject
								</button>
								<button class="btn btn-success"
									ng-if="(miscellaneousApprove.firstLevelStatus=='Approved' && miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected' && miscellaneousApprove.secondLevelRejectStatus!='Rejected') 
									&& (userDetails.userId =='M001' || userDetails.userId =='E1134' || userDetails.userId =='E403' || userDetails.userId =='E046' || userDetails.userId =='E367' || userDetails.userId =='E1137' || userDetails.userId =='E414' || userDetails.userId =='E868'
									 || userDetails.userId =='E1309' || userDetails.userId =='E1427')"
									type="submit"
									data-ng-click="approveSecondLevel(miscellaneousApprove)"
									style="background-color: blue; border-color: blue;">
									<i class="fa fa-save"></i> Second Level Approve
								</button>
								<button class="btn btn-danger"
									ng-if="(miscellaneousApprove.firstLevelStatus=='Approved' && miscellaneousApprove.secondLevelStatus!='Approved' && miscellaneousApprove.firstLevelRejectStatus!='Rejected' && miscellaneousApprove.secondLevelRejectStatus!='Rejected') 
									&& (userDetails.userId =='M001' || userDetails.userId =='E1134' || userDetails.userId =='E403' || userDetails.userId =='E046' || userDetails.userId =='E367' || userDetails.userId =='E1137' || userDetails.userId =='E414' || userDetails.userId =='E868'
									 || userDetails.userId =='E1309' || userDetails.userId =='E1427')"
									type="submit"
									data-ng-click="rejectSecondLevel(miscellaneousApprove)"
									style="background-color: grey; border-color: blue;">
									<i class="fa fa-save"></i> Second Level Reject
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>