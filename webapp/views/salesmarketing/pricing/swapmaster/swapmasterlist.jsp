<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="col-sm-12 col-md-12 col-lg-12" style="display: block;margin-left: -14.8%;padding-top: 1%;padding-bottom: 1%;">
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewDeclarationList();">
						Swap Declaration
					</button>
				</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_12" st-sort="swapdec">Swap Dec</th>
							<th class="sorting width_12" st-sort="vessel">Swap Type</th>
							<th class="sorting width_12" st-sort="voyage">Partners</th>
							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td>{{objItem.swapDec}}</td>
							<td>{{objItem.swapType}}</td>
							<td>{{objItem.partners}}</td>

							<td class="width_10 td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objItem.swapId,$index)"></i>
									</span>
								</security:authorize> 
								<security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objItem.swapId,$index)" style="margin-left: 3%;"></i>
									</span>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${df_app}')">
									<span> <i class="fa fa-eye text-warning text"
										data-ng-click="ViewRow(objItem.swapId,$index)" style="margin-left: 3%;color: darkslategray !important;"></i>
									</span>
								</security:authorize>
								</td>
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