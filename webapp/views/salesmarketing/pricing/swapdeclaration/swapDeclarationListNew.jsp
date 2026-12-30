<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_12" st-sort="swapdec">Swap Declaration</th>
							<th class="sorting width_12" st-sort="swapType">Swap Type</th>
<!-- 							<th class="sorting width_12" st-sort="cycles">Cycles</th> -->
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
<!-- 							<td>{{objItem.cycles}}</td> -->

							<td class="width_10 td-actions text-center"> 
							<security:authorize access="hasRole('${form_code}_${df_app}')">
									<span ng-if="!objItem.showAdd"> <i class="fa fa-eye text-warning text"
										data-ng-click="ViewRow(objItem.swapDecId,$index)" style="color: darkslategray !important;"></i>
									</span>
								</security:authorize>
							<span ng-if="objItem.showAdd"> <i class="fa fa-plus  text" data-ng-click="addSwapDec(objItem)" style="margin-left: 3%;color: darkorange;"></i></span>
							<security:authorize access="hasRole('${form_code}_${modify}')">
									<span ng-if="!objItem.showAdd"> <i class="fa  fa-pencil text-success text" data-ng-click="EditRow(objItem.swapDecId,$index)" style="margin-left: 3%;"></i></span>
<%-- 								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
									<span ng-if="!objItem.showAdd"> <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.swapDecId,$index)" style="margin-left: 3%;"></i> </span>
<%-- 								</security:authorize> --%>
<!--                                      <span ng-if="objItem.showAdd"> <i class="fa fa-paperclip text" data-ng-click="addSwapDecExcessRate(objItem,$index)" style="color: orange;"></i></span> -->
                                    <span ng-if="!objItem.showAdd"> <i class="fa fa-paperclip text" data-ng-click="editSwapDecExcessRate(objItem.swapDecId,$index)" style="color: navy;margin-left: 3%;"></i></span>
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