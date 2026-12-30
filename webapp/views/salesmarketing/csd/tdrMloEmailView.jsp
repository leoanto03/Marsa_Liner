<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">TDR-MLO Email Bank </div>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-2 control-label">Search</label>
							<div class="col-md-5">
								<selectivity list="emailServiceList" property="emailService.serviceCode" id="service_id"></selectivity>
								   
							</div>
						</div>
					</fieldset>
				</div>
			</div>
			
		</div>
	</div>
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			 <%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- <th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th> -->
							<th class="width_5">Port/Short Name</th>
							<th class="width_5">Type</th>
							<th class="width_10">Email</th>
							<th class="width_1">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="emailBank in displayedCollection">
							<!-- <td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td> -->
							<td>{{emailBank.serviceCode}}</td>
							<td>{{emailBank.typeofMails}}</td>
							<td>{{emailBank.emailId}}</td>
							<td class=" td-actions text-center">
							 <security:authorize access="hasRole('${form_code}_${modify}')">
							<span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="edit(emailBank)"></i>
							</span>
							</security:authorize>
							 <security:authorize access="hasRole('${form_code}_${delete}')">
							 <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="emailDelete(emailBank,$index)"></i>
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
