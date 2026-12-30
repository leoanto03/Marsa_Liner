<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales & Marketing</a></li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">Pricing</a>
				</li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">Swap
						Declaration</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(swapDeclar)">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>


							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="swapDeclar.validFrom" placeholder='dd/mm/yyyy' />
										<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="swapDeclar.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Swap number</label>
								<div class="col-md-6">
									<selectivity list="swapNoList" property="swapNo" id="swapNo_id"
										object="swapDeclar.swapNo"></selectivity>

								</div>
							</div>


						</fieldset>
					</div>
					

				</div>
				<div class="row text-center">
					<div class="row">
						<div class="col-md-12 ">
						<security:authorize access="hasRole('${form_code}_${search}')">
							<button class="btn btn-success" type="submit" tooltip="Search">
								<i class="fa fa-search"></i>
							</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" tooltip="Reset">
								<i class="fa fa-undo"></i>
							</button>
							<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-primary" type="button"
								ng-click="addData()" tooltip="Add">
								<i class="fa fa-plus"></i>
							</button>
</security:authorize>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Swap
						Declaration List</a></li>
			</ol>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_12" st-sort="swapNo">Swap No</th>							
							<th class="sorting width_28" st-sort="vessel">Vessel</th>
							<th class="sorting width_12" st-sort="validFrom">FROM DATE</th>
							<th class="sorting width_20" st-sort="validTo">TO DATE</th>
							<th class="sorting width_10" st-sort="createDate">Created
								Date</th>
							
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a
								href="#/swapdeclaration/view/{{objTranslationItem.swapNo}}">
									<span tooltip="{{objTranslationItem.swapNo}}"
									class="tool-tip-span">{{objTranslationItem.swapNo}}</span>
							</a></td>							
							<td><span tooltip="{{objTranslationItem.vessel}}"
								class="tool-tip-span">{{objTranslationItem.vessel}}</span></td>
								<td><span tooltip="{{objTranslationItem.validFrom}}"
								class="tool-tip-span">{{objTranslationItem.validFrom}}</span></td>
							<td><span tooltip="{{objTranslationItem.validTo}}"
								class="tool-tip-span">{{objTranslationItem.validTo}}</span></td>
							<td><span tooltip="{{objTranslationItem.createDate}}"
								class="tool-tip-span">{{objTranslationItem.createDate}}</span></td>

							<td class="td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${modify}')"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRowBtn(objTranslationItem.swapNo)"
									tooltip="Edit"></i>
							</span></security:authorize>
							<security:authorize access="hasRole('${form_code}_${delete}')">
							 <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objTranslationItem.swapNo,$index)"
									tooltip="Delete"></i>
							</span>
							</security:authorize></td>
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
