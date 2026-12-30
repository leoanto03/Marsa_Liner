<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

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

#loading-bar-spinner {
    pointer-events: all;
    border: none;
	width: 100%;
    height: 100%;
	cursor: wait;
    background-color: rgba(0, 0, 0, 0.6);
    left:0px !important;
    top:0% !important;
	display: flex;
	align-items: flex-start;
	justify-content: center;
	padding-top: 50px;
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp" %>
			</div>
		</div>
	</div>
	<input type="hidden" value="${form_code}" id="form_code_id">
	<div class="wrapper-md">
		
		<!-- Header -->
		
		<div class="panel panel-default">
			<div class="panel-heading font-bold">Correction Request Changes</div>
			<div class="panel-body form-horizontal">
				<div class="row book-widget-row">

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-6">
								<selectivity list="voyageList" property="searchObj.voyage" id="voyage" name="voyage" data-ng-model="searchObj.voyage"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Port</label>
							<div class="col-md-6">
								<selectivity list="portList" property="searchObj.port" id="port" name="port" data-ng-model="searchObj.port"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Account</label>
							<div class="col-md-6">
								<selectivity list="accountHeadList" property="searchObj.accountHead" id="accountHead" name="accountHead" data-ng-model="searchObj.accountHead"></selectivity>
							</div>
						</div>
					</div>

				</div>
				<div align="center">
					<div class="row panel-body">
						<div class="col-md-12 ">
							<button class="btn btn-success" type="button" data-ng-click="search();">
								<i class="fa fa-search"></i> Search
							</button>
							 <button class="btn btn-danger" type="button" data-ng-click="refreshVoyage();">
								 Refresh
							</button> 
							
							<button id="exportXl" type="button"
									class="btn btn-primary btn-m"
									ng-click="export()">Export To Excel</button>
								<a id="BQExport" stype="display:none"
									href="filePath/estimatesAfterCorrectionReport.xls"
									download="estimatesAfterCorrectionReport.xls"></a>
									
									
							
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<br><br>
							<div class="btn btn-sm btn-danger">
								<div>
								<label ng-class="{'highlighted': pendingFilter}"> <input
									type="checkbox" ng-model="pendingStatus"
									ng-change="filterList()" /> <strong>Pending</strong>
									&nbsp;
								</label> &nbsp; <label ng-class="{'highlighted': approvalFilter}">
									<input type="checkbox" ng-model="approveStatus"
									ng-change="filterList()" /> <strong>Approved</strong>
								</label>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		
		<!-- End of Header-->
		
		<!-- Table -->
		<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="correctionList">
			<div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
				<%@include file="/views/layout/panel-header-no-breadcrumb.jsp" %>
			</div>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
									</label></th>
								<th class="sorting" st-sort="voyage">Voyage</th>
								<th class="sorting" st-sort="port">Port</th>
								<th class="sorting" st-sort="accountHeadCode">Account Head</th>
								<th class="sorting" st-sort="accountHeadName">Expense</th>
								<th class="sorting" st-sort="estAmount" style="text-align: right;">Estimate Amount</th>
								<th class="sorting" st-sort="corrEstAmount" style="text-align: right;">Corrected Estimate Amount</th>
								<th class="sorting" st-sort="difference" style="text-align: right;">Difference</th>
								<th class="sorting" st-sort="reason">Reason</th>
								<th class="sorting" st-sort="status">Status</th>
								<th class="sorting" st-sort="portCode">Approved Date</th>
								<th class="sorting" st-sort="journalNo">Journal No</th>
								<th class="sorting" st-sort="refreshBy">Refreshed By</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="bean in displayedCollection">
								<td class=""><label class="i-checks m-b-none" ng-if="bean.status == 'PENDING'"> <input type="checkbox" name="post[]" ng-model="bean.select">
										<i></i>
									</label></td>
								<td class="">{{bean.voyage}}</td>
								<td class="">{{bean.port}}-{{bean.portSequence}}</td>
								<td class="">{{bean.accountHeadName}}</td>
								<td class="sorting ">{{bean.accountHeadNameDr}}</td>
								<td class="sorting ">{{bean.estAmount}}</td>
								<td class="sorting ">{{bean.corrEstAmount}}</td>
								<td class="sorting ">{{bean.difference}}</td>
								<td class="sorting ">{{bean.reason}}</td>
								<td class="sorting ">{{bean.status}}</td>
								<td class="sorting ">{{bean.approvedDate.substring(0, bean.approvedDate.indexOf('.'))}}</td>
								<td class="sorting ">
								<a class="tool-tip-span font-blue"
										ng-click="printJournalVoucherDiv(bean.journalNo)">{{bean.journalNo}}</a></td>
								<td class="sorting ">{{bean.refreshBy}}</td>
								<td class="td-actions text-center">
									<span ng-if="bean.status == 'PENDING'">
										<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteEntry(bean.id)"></i>
									</span>
									<span ng-if="bean.status == 'PENDING'">
										<i class="fa fa-check text-info-dker text padding-left-10" data-ng-click="openPopup(bean)"></i>
									</span>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp" %>
				</footer>
				<div class="text-center" style="margin-top: 5px;">
					<button class="btn btn-info" ng-click="openPopup()">Post JVPR</button>
					<!-- <button class="btn btn-danger" ng-click="deleteEntries()">Delete</button> -->
				</div>
			</div>
		</div>
		<!-- End of Table -->
	</div>
</div>
<script type="text/ng-template" id="approvePopup">  
 
<div class="wrapper-md">
  <div class="panel-body float-left padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date </legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;"> *</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="popupBean.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
        
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()" ng-disabled="isApproving">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>