
<style>
.ngdialog-overlay {
	
}

.ngdialog {
	z-index: 1000;
}

.selectivity-backdrop {
	z-index: 0;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 70%;
	position: absolute;
	top: 20%;
	right: 5%;
	left: 5%;
	margin: 0 auto;
}

.multiselect-container {
	overflow-y: scroll;
	max-height: 200px;
}
</style>

<div class="panel panel-default panel-default-form"
	style="border: 0px solid Red">
	<div class="panel-heading panel-heading-form font-bold">
		<!-- 		<ol class="breadcrumb inline-block padding-left-10" -->
		<!-- 			style="border: 0px solid Red"> -->
		<!-- 			<!-- 			<li><a>Master</a></li> -->

		<!-- 			<!-- 			<li><a x-ui-sref="app.master.phc.container">user</a></li> -->
		<!-- 			<li>Stack Update</li> -->
		<!-- 		</ol> -->
	</div>
	<div class="panel-body">
		<form class="form-horizontal" name="stackSelectForm" role="form"
			novalidate method="post">
			<div class="row">
				<div class="col-sm-12 col-md-12">
					<div class="form-group">
						<label class="col-md-4 control-label"> Stack </label>
						<div class="col-md-8">
							<!-- 							<select ng-model="pop.stack" multiple="multiple" id="stack" -->
							<!-- 								name="stack" -->
							<!-- 								ng-options="option.id as option.text for option in stackList"> -->
							<!-- 							</select> -->

							<ui-select multiple ng-model="pop.stack" ng-property="pop.stack" name="stack"
								search-enabled="searchEnabled" id="mulPort" friendly-name="Port"
								validation="required" theme="select2" style="width: 300px;">
								<ui-select-match placeholder="Select...">{{$item.text}}
									</ui-select-match>
							<ui-select-choices
								repeat="r.id as r in stackList | filter: $select.search">{{r.text}}
							</ui-select-choices> </ui-select>

						</div>
					</div>
				</div>



				<!-- 				<div class="panel-body float-left padding-0"> -->
				<!-- 					<div class="table-responsive "> -->
				<!-- 						<table class="table table-striped table-hover dataTable no-footer"> -->
				<!-- 							<thead class="dataTables-Main-Head"> -->
				<!-- 								<tr> -->
				<!-- 									<th class="width_1"></th> -->
				<!-- 									<th class="sorting" >Stack Name</th> -->
				<!-- 									<th class="sorting">Date</th> -->
				<!-- 									<th class="sorting" >Supplier</th> -->
				<!-- 									<th class="sorting" >Description</th> -->
				<!-- 									<th class="sorting" >Reversed For</th> -->
				<!-- 									<th class="sorting">User</th> -->
				<!-- 									<th>Action</th> -->
				<!-- 								</tr> -->
				<!-- 							</thead> -->
				<!-- 							<tbody class="dataTables-Main-Body"> -->
				<!-- 								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
				<!-- 									ng-repeat="objPuInvHdrLstBean in displayedCollection"> -->
				<!-- 									<td class=""><label class="i-checks m-b-none"> <input -->
				<!-- 											type="checkbox" name="post[]"> <i></i> -->
				<!-- 									</label> -->
				<!-- 									<td><span ng-if="objPuInvHdrLstBean.urIsView=='t'"> -->
				<!-- 											<a ng-click="view(objPuInvHdrLstBean.puchaseInvoiceNo)"> -->
				<!-- 												<span tooltip="{{objPuInvHdrLstBean.puchaseInvoiceNo}}" -->
				<!-- 												class="tool-tip-span font-blue">{{objPuInvHdrLstBean.puchaseInvoiceNo}}</span> -->
				<!-- 										</a> -->
				<!-- 									</span> <span ng-if="objPuInvHdrLstBean.urIsView=='f'"> <span -->
				<!-- 											tooltip="{{objPuInvHdrLstBean.puchaseInvoiceNo}}" -->
				<!-- 											class="tool-tip-span">{{objPuInvHdrLstBean.puchaseInvoiceNo}}</span> -->
				<!-- 									</span></td> -->
				<!-- 									<td class="sorting ">{{objPuInvHdrLstBean.puchaseInvoiceDate}}</td> -->
				<!-- 									<td class="sorting ">{{objPuInvHdrLstBean.supplier}}</td> -->
				<!-- 									<td class="sorting ">{{objPuInvHdrLstBean.description}}</td> -->
				<!-- 									<td class="sorting ">{{objPuInvHdrLstBean.reversedFor}}</td> -->
				<!-- 									<td class="sorting ">{{objPuInvHdrLstBean.createdBy}}</td> -->
				<!-- 									<td class="sorting" ng-if="objPuInvHdrLstBean.verified"> -->
				<!-- 										 ng-if = "objPuInvHdrLstBean.verified && objPuInvHdrLstBean.loginId == 'E108'"> -->
				<!-- 										<security:authorize -->
				<%-- 											access="hasRole('${form_code}_${loc_flag}')"> --%>
				<!-- 											<i class="glyphicon glyphicon-ok-sign text-success text"></i>Verified -->
				<!-- 	       </security:authorize> -->
				<!-- 									</td> -->
				<!-- 									<td class="sorting" ng-if="!objPuInvHdrLstBean.verified"> -->
				<!-- 										<security:authorize -->
				<%-- 											access="hasRole('${form_code}_${loc_flag}')"> --%>
				<!-- 											<button ng-model="add" class="btn btn-success" -->
				<!-- 												class="btn btn-success" -->
				<!-- 												ng-click="verified(objPuInvHdrLstBean)">Verify</button> -->
				<!-- 										</security:authorize> -->
				<!-- 									</td> -->
				<!-- 									<td class="sorting " ng-if = "!objPuInvHdrLstBean.verified && objPuInvHdrLstBean.loginId == 'E108'">
<!-- 	       <button ng-model="add" class="btn btn-success"  -->
				<!-- 														 class="btn btn-success" ng-click="verified(objPuInvHdrLstBean)"> -->
				<!-- 														Verify -->
				<!-- 													</button> -->
				<!-- 													</td> -->
				



				<%-- 									<td class=" td-actions text-center" >
<%-- 	        <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
				<%-- 	         <span ng-if="objPuInvHdrLstBean.urIsEdit=='true'"> --%>
				<%-- 	          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i> --%>
				<%-- 	         </span> --%>
				<%-- 	        </security:authorize> --%>
				<%-- 	        <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
				<%-- 	         <span ng-if="objPuInvHdrLstBean.urIsDelete=='true'"> --%>
				<%-- 	          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i> --%>
				<%-- 	         </span> --%>
				<%-- 	        </security:authorize> --%>
				<%-- 	       </td> --%>
				
				<!-- 								</tr> -->
				<!-- 							</tbody> -->
				<!-- 						</table> -->
				<!-- 					</div> -->
				<!-- 					<footer class="panel-footer panel-footer-list"> -->
				<%-- 						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
				<!-- 					</footer> -->
				<!-- 				</div> -->

			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" type="button"
							ng-click="updatePop()">
							<i class="fa fa-save"></i> Update
						</button>

						<button class="btn btn-danger" ng-click="cancelPop()"
							type="button">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>


	</div>
</div>