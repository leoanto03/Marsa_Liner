<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<%-- <security:authorize access="hasRole('F0316_S')" var="isSearch" />
<security:authorize access="hasRole('F0316_A')" var="isAdd" /> --%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10">Vendor Code</th>
							<th class="sorting width_10">Vendor Acct Code</th>
							<th class="sorting width_30">Vendor Name</th>
							<th class="sorting width_10">Vendor Short Name</th>
							<th class="sorting width_5">Active / In Active (For Past 2 Yrs)</th>
							<!--        <th class="text-center">Action</th> -->
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objManageSurveyItem in displayedCollection">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td ng-if="objManageSurveyItem.active == 'N'" style="color: red;" ng-bind="objManageSurveyItem.vendorCode"></td>
							<td ng-if="objManageSurveyItem.active == 'Y'" ng-bind="objManageSurveyItem.vendorCode"></td>
							<td ng-if="objManageSurveyItem.active == 'N'" style="color: red;" ng-bind="objManageSurveyItem.acctHeadCode"></td>
							<td ng-if="objManageSurveyItem.active == 'Y'" ng-bind="objManageSurveyItem.acctHeadCode"></td>
							<td ng-if="objManageSurveyItem.active == 'N'" style="color: red;" ng-bind="objManageSurveyItem.vendorName"></td>
							<td ng-if="objManageSurveyItem.active == 'Y'" ng-bind="objManageSurveyItem.vendorName"></td>
							<td ng-if="objManageSurveyItem.active == 'N'" style="color: red;" ng-bind="objManageSurveyItem.vendorShortName"></td>
							<td ng-if="objManageSurveyItem.active == 'Y'" ng-bind="objManageSurveyItem.vendorShortName"></td>
							<td ng-if="objManageSurveyItem.active == 'Y'">
							<span> 
							<i class="fa fa-check" aria-hidden="true" style="color: springgreen;font-size: large;padding-left: 40%;"></i>
							</span>
							</td>
							<td ng-if="objManageSurveyItem.active == 'N'">
							<span> 
							<i class="fa fa-times" aria-hidden="true" style="color: red;font-size: large;padding-left: 40%;"></i>
							</span>
							</td>
							<%-- 							<td class=" td-actions text-center"><security:authorize --%>
							<%-- 									access="hasRole('${form_code}_${modify}')"> --%>
							<!-- 									<span> <i class="fa  fa-pencil text-success text" -->
							<!-- 										data-ng-click="editRow(objManageSurveyItem.manageId,$index)"></i> -->
							<!-- 									</span> -->
							<%-- 								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
							<!-- 									<span> <i class="fa fa-trash-o text-danger-dker text" -->
							<!-- 										data-ng-click="deleteRow(objManageSurveyItem.manageId,$index)"></i> -->
							<!-- 									</span> -->
							<%-- 								</security:authorize></td> --%>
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