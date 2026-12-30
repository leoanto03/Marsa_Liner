<style>
.black {
	background-color: #FFFFFF;/* #FFFFFF; */
}

.white {
	background-color: #fff4f4;  /* ff8080; */
}
</style>


<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">


		<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
		<%@ taglib prefix="security"
			uri="http://www.springframework.org/security/tags"%>
		<security:authorize access="hasRole('F0220_${add}')" var="isAdd" />
		<security:authorize access="hasRole('F0220_${delete}')" var="isDelete" />
		<security:authorize access="hasRole('F0220_${upload}')" var="isUpload" />
		<security:authorize access="hasRole('F0220_${search}')" var="isSearch" />
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0">
			<div class="row  m-n">
				<div
					class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
					<!-- <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs> -->

					<ol class="breadcrumb inline-block padding-left-10">
						<li><a>Master</a></li>
						<li><a>General</a></li>
						<li><a x-ui-sref="#">Project Declaration</a></li>
					</ol>
					<!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
				</div>
				<div class="col-md-6 text-right padding-right-0">
					<div class="row">
						<div class="col-md-6 p-r-3">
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
							<c:if test="${isUpload}">
								<button class="btn btn-sm btn-primary" ng-click="fileUpload()"
									ng-hide="hideUploadIcon">
									<span class="fa fa-upload"></span>
								</button>
							</c:if>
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
							<!--   <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel1()" ng-show = "showExcel">
      <span class="fa fa-download"></span>
     </button> -->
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




		<%-- <security:authorize access="hasRole('F0220_${add}')" var="isAdd" />
<security:authorize access="hasRole('F0220_${delete}')" var="isDelete" />
<security:authorize access="hasRole('F0220_${upload}')" var="isUpload" />
<security:authorize access="hasRole('F0220_${search}')" var="isSearch" /> --%>
		<%--   <%@include file="/views/layout/panel-header.jsp"%>
 --%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped dataTable no-footer">
					<!--  -->
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<!-- <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th> -->
							<th class="sorting width_30" st-sort="serviceCode">PROJECT
								CODE</th>
							<th class="sorting width_10" st-sort="serviceName">SERVICE</th>
							<th class="sorting width_10" st-sort="vesselName">VESSEL</th>
							<th class="sorting width_10" st-sort="createBy">CREATED BY</th>
							<th class="sorting width_10" st-sort="createName">CREATED DATE</th>
							<th class="sorting width_10" st-sort="modifiedBy">MODIFIED BY</th>
							<th class="sorting width_10" st-sort="modifiedName">MODIFIED DATE</th>
							<th class="sorting width_10" st-sort="modifiedName">IS_DRAFTED</th>
							<th class="text-center">ACTION</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"
							ng-repeat="objDistanceItem in displayedCollection" >
							<!-- ng-style="getStyle(objDistanceItem)" -->

							<td rowspan="{{objDistanceItem.rows}}" ng-class="objDistanceItem.color"
								ng-if="!objDistanceItem.matchPreviousRow && objDistanceItem.vesselconDraft=='YES'">
								 <span class="tool-tip-span font-red">{{objDistanceItem.serviceCode}}</span></td>
								 
							<td rowspan="{{objDistanceItem.rows}}" ng-class="objDistanceItem.color"
								ng-if="!objDistanceItem.matchPreviousRow && objDistanceItem.vesselconDraft=='NO'">
								 <span class="tool-tip-span font-blue">{{objDistanceItem.serviceCode}}</span></td>

							<td rowspan="{{objDistanceItem.rows}}"
								ng-class="objDistanceItem.color"
								ng-if="!objDistanceItem.matchPreviousRow && objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.serviceName}}</span></td>

							<td rowspan="{{objDistanceItem.rows}}"
								ng-class="objDistanceItem.color"
								ng-if="!objDistanceItem.matchPreviousRow && objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.serviceName}}</span></td>


							<td ng-if="objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.vesselId}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.vesselId}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.created_by}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.created_by}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.created_dt}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.created_dt}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.modified_by}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.modified_by}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='YES'"><span
								class="tool-tip-span font-red">{{objDistanceItem.modified_dt}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'"><span
								class="tool-tip-span font-blue">{{objDistanceItem.modified_dt}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='YES'" style="text-align: center"><span
								class="tool-tip-span font-red" >{{objDistanceItem.vesselconDraft}}</span></td>

							<td ng-if="objDistanceItem.vesselconDraft=='NO'" style="text-align: center"><span
								class="tool-tip-span font-blue" >-</span></td>

								
							<td class=" td-actions text-center"><security:authorize
									access="hasRole('F0220_${modify}')">
									<!-- <span ng-if="objDistanceItem.trade != 'Approve' && objDistanceItem.trade == 'Reject' || objDistanceItem.trade =='Pending'" > -->
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRow(objDistanceItem.serviceNo,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('F0220_${delete}')">
									<span> <i
										class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objDistanceItem.serviceNo,$index) "></i>
									</span>
								</security:authorize> <span> <i class="fa fa-eye"
									data-ng-click="view(objDistanceItem.serviceNo,$index)"></i>
							</span> <security:authorize access="hasRole('F0220_${modify}')">
									<!-- <span ng-if="objDistanceItem.trade != 'Approve' && objDistanceItem.trade == 'Reject' || objDistanceItem.trade =='Pending'" > -->
									<span ng-if="!objDistanceItem.matchPreviousRow"> <i
										class="fa fa-plus"
										data-ng-click="addNewone(objDistanceItem.serviceCode,objDistanceItem.serviceName,$index)"></i>
									</span>
								</security:authorize></td>


						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>