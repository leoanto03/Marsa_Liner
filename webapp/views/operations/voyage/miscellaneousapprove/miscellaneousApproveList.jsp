<style>
.brk {
	width: 120px;
	display: block;
	word-break: break-all;
}

.active {
	color: green !important;
}

.inactive {
	color: red !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list  font-bold">
			<%@include file="/views/layout/panel-header.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<br> <span style="color: red;"> &nbsp;&nbsp;&nbsp; => <b>GREEN</b> - Both Levels
				Is Approved, <b>RED</b> - Anyone Levels Is Rejected, <b>BLACK</b> -
				Not yet Approved / Rejected
			</span><br><br>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_8" st-sort="miscNo">Misc No</th>
							<th class="sorting width_8" st-sort="vesselCode">Vessel</th>
							<th class="sorting width_8" st-sort="voyageCode">Voyage</th>
							<th class="sorting width_8" st-sort="portCode">Port Code</th>
							<th class="sorting width_8" st-sort="expenseCode">Expense
								Type</th>
							<th class="sorting width_10" st-sort="bcAmount">Expense
								Amount (USD)</th>
							<th class="sorting width_10" st-sort="sailingDate">Sailing Date</th>
							<th class="sorting width_10" st-sort="lastStatus">Last Status</th>
							<th class="sorting width_10" st-sort="lastUpdatedDate">Last Status Updated Time</th>
							<!-- <th class="sorting width_8" st-sort="firstLevelStatus">First
								Level Status</th>
							<th class="sorting width_10" st-sort="firstLevelApprover">First
								Level Approver / Rejector</th>
							<th class="sorting width_8" st-sort="secondLevelStatus">Second
								Level Status</th>
							<th class="sorting width_10" st-sort="secondLevelApprover">Second
								Level Approver / Rejector</th> -->
							<th class="sorting  width_12" st-sort="fileList">Attachments</th>
							<th class="sorting width_8" st-sort="action">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">

							<td class=""
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td>
							<td class=""
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td>
							<td class=""
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'"><a
								ng-click="view(objTranslationItem.miscNo)"> <span
									tooltip="{{objTranslationItem.miscNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.miscNo}}</span>
							</a></td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'"><a
								ng-click="view(objTranslationItem.miscNo)"> <span
									tooltip="{{objTranslationItem.miscNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.miscNo}}</span>
							</a></td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'"><a
								ng-click="view(objTranslationItem.miscNo)"> <span
									tooltip="{{objTranslationItem.miscNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.miscNo}}</span>
							</a></td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.vesselCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.vesselCode}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.vesselCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.voyageCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.voyageCode}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.voyageCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.portCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.portCode}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.portCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.expenseCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.expenseCode}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.expenseCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.bcAmount}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.bcAmount}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.bcAmount}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.sailingDate}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.sailingDate}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.sailingDate}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.lastStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.lastStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.lastStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.lastUpdatedDate}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.lastUpdatedDate}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.lastUpdatedDate}}</td>

							<!-- <td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.firstLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.firstLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.firstLevelStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.firstLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.firstLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.firstLevelApprover}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.secondLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.secondLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.secondLevelStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.secondLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.secondLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.secondLevelApprover}}</td> -->

							<td
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: black">{{filelist.filename}}</a>
								</div>
							</td>
							<td
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
								</div>
							</td>
							<td
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="miscApprovePath/{{objTranslationItem.miscNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: red">{{filelist.filename}}</a>
								</div>
							</td>

							<td><security:authorize
									access="hasRole('${form_code}_${approve}')">
									<span
										ng-if="objTranslationItem.firstLevelStatus=='Not Approved' && objTranslationItem.secondLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected' && objTranslationItem.secondLevelRejectStatus!='Rejected'">
										<i class="fa fa-check text-info-dker text padding-left-10"
										id="approvebutton"
										ng-click="confirmFirstLevel(objTranslationItem)"
										tooltip="Approve"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${export}')">
									<span
										ng-if="objTranslationItem.firstLevelStatus=='Approved' && objTranslationItem.secondLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected' && objTranslationItem.secondLevelRejectStatus!='Rejected'">
										<i class="fa fa-check text-info-dker text padding-left-10"
										id="approvebutton"
										ng-click="confirmSecondLevel(objTranslationItem)"
										tooltip="Approve"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<!-- <span
										ng-if="objTranslationItem.delete == true && objTranslationItem.firstLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected' && objTranslationItem.secondLevelStatus=='Not Approved' && objTranslationItem.secondLevelRejectStatus!='Rejected'">
										<i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.miscNo,$index)"></i>
									</span> -->
								</security:authorize> <security:authorize
									access="hasRole('${form_code}_${approve}')"><span> <i class="fa fa-info-circle text-primary"
									style="cursor: pointer; color: red" id="infoButton"
									ng-click="infoDetails(objTranslationItem)"
									data-toggle="tooltip" data-original-title="Info" tooltip></i>
							</span></security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="allocatedInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" > Details Info </legend>
</tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Vessel Code</td>
		<td align="center">{{charges.vesselCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Voyage Code</td>
		<td align="center">{{charges.voyageCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">portCode</td>
		<td align="center">{{charges.portCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Expense Code</td>
		<td align="center">{{charges.expenseCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">BC Amount</td>
		<td align="center">{{charges.bcAmount}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">TC Amount</td>
		<td align="center">{{charges.tcAmount}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Exchange Rate</td>
		<td align="center">{{charges.exchangeRate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Currency Code</td>
		<td align="center">{{charges.currencyCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Created By </td>
		<td align="center">{{charges.createdBy}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Created Date </td>
		<td align="center">{{charges.createdDate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">First Level Status</td>
		<td align="center">{{charges.firstLevelStatus}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">First Level Approver / Rejector </td>
		<td align="center">{{charges.firstLevelApprover}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">First Level Approved / Rejected Date </td>
		<td align="center">{{charges.firstLevelDate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">First Level Approved / Rejected Remarks </td>
		<td align="center">{{charges.firstLevelReview}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Second Level Status</td>
		<td align="center">{{charges.secondLevelStatus}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">second Level Approver / Rejector </td>
		<td align="center">{{charges.secondLevelApprover}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Second Level Approved / Rejected Date </td>
		<td align="center">{{charges.secondLevelDate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Second Level Approved / Rejected Remarks </td>
		<td align="center">{{charges.secondLevelReview}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Sailing Date </td>
		<td align="center">{{charges.sailingDate}}</td>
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