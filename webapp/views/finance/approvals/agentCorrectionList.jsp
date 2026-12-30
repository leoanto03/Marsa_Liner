
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id" />
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<span class="padding-left-10"> <a
					class="btn btn-success btn-sm"
					data-ng-click="helpVideo('Unbudgeted_Cost_GFS','Claim For Unbudgeted Cost Help')">Help
						video </a>
				</span>

				<!-- 	<button class="btn btn-primary" data-ng-click="Excelpath()">
										<span class="fa fa-file-excel-o"> Export to Excel</span> 
									</button> -->

			</div>



		</div>

		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Agent </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="agentList" property="claim.agent" id="agent"
									form-name="agentCorrectionForm" validation="required"
									friendly-name="agent" name="agent" ng-model="claim.agent"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">From Date</label>
							<div class="col-md-6 inputGroupContainer">
								<ng-bs3-datepicker data-ng-model="claim.fromDate"
									date-format="DD/MM/YYYY" />
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">To Date </label>
							<div class="col-md-6 inputGroupContainer">
								<ng-bs3-datepicker data-ng-model="claim.toDate"
									date-format="DD/MM/YYYY" />
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">Status </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="statusList1" property="claim.status"
									id="status" form-name="agentCorrectionForm"
									friendly-name="status" name="status" ng-model="claim.status"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>


				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">Month </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="monthList" property="claim.month" id="month"
									form-name="agentCorrectionForm" friendly-name="month"
									name="month" ng-model="claim.month"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">Year </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="yearList" property="claim.year" id="year"
									form-name="agentCorrectionForm" friendly-name="year"
									name="year" ng-model="claim.year"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">MSA Month </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="monthList" property="claim.msaMonth"
									id="msaMonth" form-name="agentCorrectionForm"
									friendly-name="msaMonth" name="msaMonth"
									ng-model="claim.msaMonth"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">MSA Year </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="yearList" property="claim.msaYear"
									id="msaYear" form-name="agentCorrectionForm"
									friendly-name="msaYear" name="msaYear" ng-model="claim.msaYear"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<!-- Added for searching optimization -->
				<div class="col-sm-12 col-md-4 col-lg-4"
					ng-show="userId == 'M001' || userId == 'E1140' || userId == 'E1428' || userId == 'E1413'">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label"> </label>
							<div class="col-md-5 inputGroupContainer">
								<input type="text" id="listSearchText"
									form-name="agentCorrectionForm" class="form-control input-sm"
									friendly-name="listSearchText" name="listSearchText"
									ng-model="listSearchText" placeholder="Search Text"></input>
							</div>
							<div class="col-md-2" style="margin-right: -10px;">
								<button class="btn btn-success btn-sm"
									ng-click="filterSearchText()">
									<span class="fa fa-search"></span>
								</button>
							</div>
						</div>
					</fieldset>
				</div>


			</div>

			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Department </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="departmentList1" property="claim.department"
									id="department" form-name="agentCorrectionForm"
									friendly-name="department" name="department"
									ng-model="claim.department"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Employee Name </label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="employeeList" property="claim.empnamesh"
									id="empnamesh" form-name="agentCorrectionForm"
									validation="required" friendly-name="empnamesh"
									name="empnamesh" ng-model="claim.empnamesh"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

			</div>



			<div align="center" class="form-actions">
				<div class="row text-center">
					<div class="col-md-12 ">

						<!-- <div class="col-md-1">
			<span class="padding-left-10" style=" margin-left: auto;">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Arrival_Report','vessel Arrival Report Help')">  Help video</a>	         	
		    </span>
		   
	   </div> -->
						<%--  <security:authorize access="hasRole('${form_code}_${search}')">  --%>



						<button class="btn btn-success" type="submit"
							ng-click="searchfilter(claim)">Search</button>

						<%-- <security:authorize	access="hasRole('${form_code}_${export}')"> --%>
						<button class="btn btn-primary" data-ng-click="exportExcel()">
							<span class="fa fa-file-excel-o"> Export to Excel</span> <a
								id="bookingreport" stype="display:none"
								href="filePath/ClaimsforunbudgetedcostList.xlsx"
								download="ClaimsforunbudgetedcostList.xlsx"></a>
						</button>
						<%-- </security:authorize>  --%>

						<%-- </security:authorize>  --%>
						<%-- <security:authorize access="hasRole('${form_code}_${upload}')">
						
						<button class="btn btn-danger" type="button" style=" background-color: blueviolet; border-color: blueviolet;" ng-click="fileUpload()">
        Upload
       </button></security:authorize> --%>


					</div>
				</div>
			</div>

		</div>
		<div class="panel panel-default">




			<div class="panel-body padding-0">
				<div class="table-responsive ">

					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>


								<th class="sorting" st-sort="agentclaim">Agent Claim</th>
								<th class="sorting" st-sort="claimId">Claim No.</th>
								<th class="sorting" st-sort="agent">Company</th>
								<th class="sorting" st-sort="agent">Agent</th>
								<th class="sorting" st-sort="natureOfExpenses">Nature/Type
									of Expenses</th>
								<th class="sorting" st-sort="vesselName">Vessel</th>
								<th class="sorting" st-sort="voyageName">Voyage</th>
								<th class="sorting" st-sort="department">Department</th>
								<th class="sorting" st-sort="level1app">Level 1 Approver</th>
								<th ng-if="isAgent" class="sorting" st-sort="level2app">Level
									2 Approver</th>
								<th ng-if="isAgent" class="sorting" st-sort="costto">Cost
									Under</th>
								<th class="sorting" st-sort="currencyCode">Currency</th>
								<th class="sorting" st-sort="tcAmount">Amount local</th>
								<th class="sorting" st-sort="bcAmount">Amount USD</th>
								<th class="sorting" st-sort="status">Status</th>
								<th class="sorting" st-sort="msa">MSA</th>
								<th class="sorting" st-sort="createdDate">Created Dt.</th>
								<th class="width_8" style="text-align: center">Action</th>
								<!-- 
								<th class="sorting" st-sort="agent">Level 1 Comment</th>
								<th class="sorting" st-sort="agent">Level 2  Comment</th>
								<th class="sorting" st-sort="mdaNo">MSA No.</th>								
								<th class="sorting" st-sort="approvedBy">To be Approved by</th>
								<th class="sorting" st-sort="status">Submitted Status</th>
								<th class="sorting" st-sort="status">Submitted Date</th>
								<th class="sorting" st-sort="claimReason">Claim Reason</th>
								<th class="sorting" st-sort="exchangeRate">Exchange Rate</th>
								 -->

								<!-- 								<th>Action</th> -->
							</tr>



						</thead>
						<tbody data-ng-repeat="objTranslationItem in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

								<!--  <td><a
									ng-click="view(objTranslationItem.agentCorrectionId)"> <span
										tooltip="{{objTranslationItem.claimId}}"
										class="tool-tip-span font-blue">{{objTranslationItem.claimId}}</span></td>  -->
								<%-- 	<security:authorize
										access="hasRole('${form_code}_${modify}')"> --%>
								<td>
									<div ng-if="claimEmp.includes(userId)">
										<a
											ng-click="approveclaim(objTranslationItem.agentCorrectionId)">
											<span tooltip="{{objTranslationItem.agentCorrectionId}}"
											class="tool-tip-span font-blue">{{objTranslationItem.agentclaim}}</span>
										</a>
									</div>

									<div ng-if="!(claimEmp.includes(userId))">
										<span tooltip="{{objTranslationItem.agentCorrectionId}}"
											class="tool-tip-span font-black">{{objTranslationItem.agentclaim}}</span>
									</div>

								</td>
								<%-- 	</security:authorize> {{objTranslationItem.claimId}}--%>



								<td data-ng-bind="objTranslationItem.claimId"></td>
								<!-- <td data-ng-bind="objTranslationItem.agentclaim"></td> -->
								<td data-ng-bind="objTranslationItem.companyCode"></td>
								<td data-ng-bind="objTranslationItem.agent"></td>
								<td data-ng-bind="objTranslationItem.natureOfExpenses"></td>
								<td data-ng-bind="objTranslationItem.vesselName"></td>
								<td data-ng-bind="objTranslationItem.voyageName"></td>
								<td data-ng-bind="objTranslationItem.department"></td>

								<td data-ng-bind="objTranslationItem.level1app"></td>
								<td ng-if="isAgent" data-ng-bind="objTranslationItem.level2app"></td>
								<td ng-if="isAgent" data-ng-bind="objTranslationItem.costto"></td>
								<td data-ng-bind="objTranslationItem.currencyCode"></td>
								<td data-ng-bind="objTranslationItem.tcAmount | number:3"></td>
								<td data-ng-bind="objTranslationItem.bcAmount | number:3"></td>
								<td data-ng-bind="objTranslationItem.status"></td>
								<td data-ng-bind="objTranslationItem.msa"></td>
								<td data-ng-bind="objTranslationItem.createdDate"></td>
								<!--   
							    <td data-ng-bind="objTranslationItem.appr1remarks"></td>
							    <td data-ng-bind="objTranslationItem.appr2remarks"></td>
								<td data-ng-bind="objTranslationItem.mdaNo"></td>								
								<td data-ng-bind="objTranslationItem.approvedBy"></td>
								<td data-ng-bind="objTranslationItem.approveStatuss"></td>
								<td data-ng-bind="objTranslationItem.submittedDate"></td>
								<td data-ng-bind="objTranslationItem.claimReason"></td>								
								<td data-ng-bind="objTranslationItem.exchangeRate"></td>
								 -->

								<td class=" td-actions text-center "><span><i
										class="fa fa-eye text-success text"
										tooltip="{{objTranslationItem.claimId}}"
										ng-click="view(objTranslationItem.agentCorrectionId)"></i> </span> <security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span ng-if="objTranslationItem.approveStatus == 'P'"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit"
											data-ng-click="editRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
									</security:authorize> <span
									ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && useremail==objTranslationItem.approvedBy && !(useremail == 'E108' || useremail == 'E578' || useremail == 'E880' || useremail == 'E956' || useremail == 'E1252' || useremail == 'E582' || useremail == 'E794' || useremail == 'E1318')"><i
										class="fa fa-pencil text-success text" data-toggle="tooltip"
										title="Edit Approve"
										data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
								</span> <span
									ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && userId == objTranslationItem.createdBy && !(userId == 'E108' || userId == 'E578' || userId == 'E880' || userId == 'E956' || userId == 'E1252' || userId == 'E582' || userId == 'E794' || userId == 'E1318')"><i
										class="fa fa-pencil text-success text" data-toggle="tooltip"
										title="Edit Approve"
										data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
								</span> <span
									ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && (userId =='E108' || userId == 'E578'|| userId == 'E880' || userId =='E956' || userId =='E1252' || userId =='E582' || userId =='E794' || userId =='E1318')"><i
										class="fa fa-pencil text-success text" data-toggle="tooltip"
										title="Edit Approve"
										data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
								</span> <%-- <security:authorize
										access="hasRole('${form_code}_${approve}')">
										<span
											ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && useremail==objTranslationItem.approvedBy"><i
											class="fa  fa-check-circle text-dark text"
											data-toggle="tooltip" title="Approve"
											data-ng-click="approveRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<span
											ng-if="objTranslationItem.status == 'Level One Approved' && (userId == 'E671' || userId == 'E108'|| userId == 'E180' || userId=='E367' || userId =='E591')"><i
											class="fa  fa-check-circle text-dark text"
											style="color: blue;" data-toggle="tooltip" title="Approve"
											data-ng-click="approvesecondRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
									</security:authorize> --%></td>

								<%-- 
								
								
									<security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span ng-if="objTranslationItem.approveStatus == 'P'"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit"
											data-ng-click="editRow(objTranslationItem.agentCorrectionId)"></i>
										</span></security:authorize>
										
										<span ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && useremail==objTranslationItem.approvedBy"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										<span ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && userId == objTranslationItem.createdBy"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										
										<span ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && (userId =='E108' || userId == 'E578')"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<security:authorize
										access="hasRole('${form_code}_${approve}')">
										<span
											ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && useremail==objTranslationItem.approvedBy"><i
											class="fa  fa-check-circle text-dark text"
											data-toggle="tooltip" title="Approve"
											data-ng-click="approveRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<span
											ng-if="objTranslationItem.status == 'Level One Approved' && (userId == 'E671' || userId == 'E108'|| userId == 'E180' || userId=='E367' || userId =='E591')"><i
											class="fa  fa-check-circle text-dark text"
											style="color: blue;" data-toggle="tooltip" title="Approve"
											data-ng-click="approvesecondRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
									</security:authorize>
									
									 --%>


								<!-- 
									
									<span><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit"
											data-ng-click="editRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										<span ><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										<span><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										
										<span ><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
									
									
									<span
											class="fa  fa-check-circle text-dark text"
											data-toggle="tooltip" title="Approve"
											data-ng-click="approveRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<span
											class="fa  fa-check-circle text-dark text"
											style="color: blue;" data-toggle="tooltip" title="Approve"
											data-ng-click="approvesecondRow(objTranslationItem.agentCorrectionId)"></i>
										</span> -->









								</td>


								<!-- LIVE
									
									<td class=" td-actions text-center " ><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span ng-if="objTranslationItem.approveStatus == 'P'"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit"
											data-ng-click="editRow(objTranslationItem.agentCorrectionId)"></i>
										</span></security:authorize>
										
										<span ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && useremail==objTranslationItem.approvedBy"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										<span ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A'  && userId == objTranslationItem.createdBy"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										
										
										<span ng-if=" objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && (userId =='E108' || userId == 'E578')"><i
											class="fa fa-pencil text-success text" data-toggle="tooltip"
											title="Edit Approve"
											data-ng-click="editRow1(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<security:authorize
										access="hasRole('${form_code}_${approve}')">
										<span
											ng-if="objTranslationItem.status == 'Pending' && objTranslationItem.approveStatus == 'A' && useremail==objTranslationItem.approvedBy"><i
											class="fa  fa-check-circle text-dark text"
											data-toggle="tooltip" title="Approve"
											data-ng-click="approveRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
										<span
											ng-if="objTranslationItem.status == 'Level One Approved' && (userId == 'E671' || userId == 'E108'|| userId == 'E180' || userId=='E367' || userId =='E591')"><i
											class="fa  fa-check-circle text-dark text"
											style="color: blue;" data-toggle="tooltip" title="Approve"
											data-ng-click="approvesecondRow(objTranslationItem.agentCorrectionId)"></i>
										</span>
									</security:authorize></td>
									
									
									-->











							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
			<!-- /panel-body -->
		</div>
	</div>
</div>
<!-- {{claimEmp}} - {{userId}}
<div ng-if="claimEmp.includes(userId)">
	true
</div>  -->
<script type="text/ng-template" id="fileModal">

 </script>