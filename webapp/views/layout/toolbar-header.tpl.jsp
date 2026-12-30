<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('${form_code}_${delete}')"
	var="isDelete" />
<security:authorize access="hasRole('${form_code}_${add}')" var="isAdd" />
<security:authorize access="hasRole('${form_code}_${upload}')"
	var="isUpload" />
	
<div>
	<div
		class="col-xs-12 col-sm-3 pull-left width_17 padding-left-0 padding-right-0">
		<div class="dataTables_filter">
			<label> <span class="input-group-addon input-sm"> <i
					class="glyphicon glyphicon-search"></i>
			</span> <input type="search" data-st-search="" class="form-control input-sm"
				placeholder="Search">
			</label>
		</div>
	</div>
	<div class="col-xs-12 col-sm-1 padding-left-0" ng-hide="isDisplay">
		<table class="ui-pg-table navtable">
			<tbody>
				<tr>
					<c:if test="${isAdd}">
						<td class="ui-pg-button ui-corner-all" title="Add new row"
							id="del_jqgrid-table-0" ng-hide="isAdd">
							<div class="btn btn-sm btn-primary" data-ng-click="add()">
								<span class="fa fa-plus"></span>
							</div>
						</td>


						<td class="ui-pg-button ui-state-disabled" style="width: 4px;"
							ng-hide="isAdd"><span class="ui-separator"></span></td>
					</c:if>
					<c:if test="${isDelete}">
						<td class="ui-pg-button ui-corner-all" id="jqgrid-table-0_iladd"
							title="Delete selected row" ng-hide="isDelete">
							<div class="btn btn-sm btn-danger"
								data-ng-click="deleteSelected()">
								<span class="fa fa-trash-o"></span>
							</div>
						</td>


						<td class="ui-pg-button ui-state-disabled" style="width: 4px;"
							ng-hide="isDelete"><span class="ui-separator"></span></td>
					</c:if>
					<c:if test="${isUpload}">
						<td class="ui-pg-button ui-corner-all" id="jqgrid-table-0_iladd"
							title="Upload" ng-hide="isUpload">
							<div class="btn btn-sm btn-success" data-ng-click="fileUpload()">
								<span class="fa fa-upload"></span>
							</div>
						</td>
					</c:if>
				</tr>
			</tbody>
		</table>
	</div>
	<div class="col-xs-12 col-sm-1 col-sm-offset-7 pull-right">
		<div class="dataTables_length">
			<label> <select name="dt_basic_length"
				aria-controls="dt_basic" class="form-control ng-pristine ng-valid"
				ng-model="itemsByPage" style="">
					<option value="50">50</option>
					<option value="100">100</option>
					<option value="150">150</option>
					<option value="300">300</option>
					<option value="500">500</option>
					<option value="999999">All</option>

			</select>
			</label>
		</div>
	</div>
</div>