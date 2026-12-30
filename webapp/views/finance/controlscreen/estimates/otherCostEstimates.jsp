
<style>

/* Highlighted state when the checkbox is selected */
.highlighted {
    color: white; /* Text color */
    background-color: #f0ad4e; /* Highlight color (orange) */
    padding: 2px 6px; /* Optional padding for better appearance */
    border-radius: 3px; /* Rounded edges */
}

/* General styling for labels to make text bold */
label {
    font-weight: bold;
    cursor: pointer;
}

/* Add some spacing between the labels */
label + label {
    margin-left: 10px;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a> Finance </a></li>
				<li><a>Control Screen</a></li>
				<li><a>Other Cost Estimates List</a></li>

			</ol>
		</div>
		<div class="panel-body">
			<div class="panel panel-default panel-default-list"
				st-table="displayedCollection" st-safe-src="rowCollection">
				<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
				<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
				<%@ taglib prefix="security"
					uri="http://www.springframework.org/security/tags"%>
				<security:authorize access="hasRole('F3824_${add}')" var="isAdd" />
				<security:authorize access="hasRole('${form_code}_${delete}')"
					var="isDelete" />
				<%-- <security:authorize access="hasRole('${form_code}_${upload}')" var="isUpload" /> --%>
				<security:authorize access="hasRole('${form_code}_${search}')"
					var="isSearch" />
				<div
					class="panel-heading panel-heading-list padding-right-0 padding-left-0">
					<div class="row  m-n">
						<div
							class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
							<state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
						</div>
						<div class="col-md-6 text-right padding-right-0">
							<div class="row">
								<div class="col-md-6 p-r-3">

									<div class="btn btn-sm btn-danger">
										<label ng-class="{'highlighted': pendingFilter}"> <input
											type="checkbox" ng-model="pendingFilter"
											ng-change="filterList()" /> <strong>Pending</strong>
										</label> &nbsp; <label ng-class="{'highlighted': approvalFilter}">
											<input type="checkbox" ng-model="approvalFilter"
											ng-change="filterList()" /> <strong>Approval</strong>
										</label>
									</div>

									<div class="btn btn-sm btn-info">
										<span ng-click="changeFont(3)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-font"></i>
										</span> <span ng-click="changeFont(1)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-plus"></i>
										</span> <span ng-click="changeFont(2)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-minus"></i>
										</span>
									</div>
									<button class="btn btn-sm btn-info" ng-click="refresh()">
										<i class="icon-refresh"></i>
									</button>
									<%--  <c:if test="${isUpload}">
     <button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
      <span class="fa fa-upload"></span>
     </button>
     </c:if> --%>
									<button class="btn btn-sm btn-dark" ng-click="fileDownload()"
										ng-show="hideDownloadIcon">
										<span class="fa fa-download"></span>
									</button>
									<c:if test="${isAdd}">
										<button class="btn btn-sm btn-success" ng-click="add()"
											ng-hide="hideAddIcon">
											<span class="fa fa-plus"></span>
										</button>
									</c:if>
									<c:if test="${isDelete}">
										<button class="btn btn-sm btn-danger"
											ng-click="deleteSelected()" ng-hide="hideEditIcon">
											<span class="fa fa-trash-o"></span>
										</button>
									</c:if>

									<button class="btn btn-sm btn-danger"
										ng-click="downloadSamplePdf()" ng-show="showPdf">
										<span class="fa fa-file-pdf-o"></span>
									</button>

									<button class="btn btn-sm btn-info" id="exportXl"
										ng-click="excel()" ng-show="showExcel">
										<span class="fa fa-file-excel-o"></span>
									</button>
									<c:if test="${isAdd}">
										<button class="btn btn-sm btn-warning"
											ng-click="bulkmodification()" ng-show="showbulkmodification"
											data-toggle="tooltip" data-placement="top"
											title="Bulk Modification">
											<i class="fa fa-pencil-square-o" aria-hidden="true"></i>
										</button>
									</c:if>
								</div>
								<div class="col-md-6  p-l-0">
									<c:choose>
										<c:when test="${isSearch}">
											<input type="text" st-search=""
												class="form-control input-sm p-tb-14 bg-white rounded padder"
												placeholder="Search">
										</c:when>
										<c:otherwise>
											<input type="text" disabled="disabled" st-search=""
												class="form-control input-sm p-tb-14 bg-white rounded padder"
												placeholder="Search">
										</c:otherwise>
									</c:choose>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th rowspan=2 class="width_1"><label
										class="i-checks m-b-none"> <input type="checkbox"
											name="post[]"> <i></i>
									</label></th>
									<th rowspan=2 class="sorting width_10" st-sort="estimateCode">Estimate
										Code</th>
									<th rowspan=2 class="sorting width_10" st-sort="costType">Cost
										Type</th>
									<th rowspan=2 class="sorting width_10" st-sort="jvNo">JV
										No</th>
									<th rowspan=2 class="sorting width_10" st-sort="voyage">Voyage
										Code</th>
									<th rowspan=2 class="sorting width_10" st-sort="port">PortCode</th>
									<th rowspan=2 class="sorting width_10"
										st-sort="debitAccountHead">Dr.Account</th>
									<th rowspan=2 class="sorting width_10"
										st-sort="creditaccounthead">Cr.Account</th>
									<th rowspan=2 class="sorting width_10" st-sort="approvedDate">Approved
										Date</th>
									<th rowspan=2 class="sorting width_10" st-sort="ststus">Approved
										Status</th>
									<th rowspan=2 class="width_5 text-center">Action</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="estimatesList in displayedCollection">
									<td class=""><label class="i-checks m-b-none"> <input
											type="checkbox" name="post[]"> <i></i>
									</label></td>
									<td><a ng-click="view(estimatesList.id)"><span
											tooltip="{{estimatesList.estimateCode}}"
											class="tool-tip-span font-red">{{estimatesList.estimateCode}}</span></a></td>
									<td>{{estimatesList.costType}}</td>
									<td><a class="tool-tip-span font-blue"
										ng-click="printJournalVoucherDiv(estimatesList.jvNoOtherCost)">{{estimatesList.jvNoOtherCost}}</a></td>
									<td>{{estimatesList.voyageId}}</td>
									<td>{{estimatesList.portCode}}</td>
									<td>{{estimatesList.debitAccountHead}}</td>
									<td>{{estimatesList.creditaccounthead}}</td>
									<td>{{estimatesList.approvedDt}}</td>
									<td>{{estimatesList.jvstatusOtherCost}}</td>

									<td class="width_05 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span ng-if="estimatesList.jvstatusOtherCost == 'Pending'">
												<i class="fa fa-plus  text"
												data-ng-click="editRow(estimatesList.id,$index)"></i>
											</span>
										</security:authorize> <span ng-if="estimatesList.jvstatusOtherCost == 'Approved'">
											<i class="fa fa-eye  text"
											data-ng-click="view(estimatesList.id)"></i>
									</span></td>
								</tr>
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>