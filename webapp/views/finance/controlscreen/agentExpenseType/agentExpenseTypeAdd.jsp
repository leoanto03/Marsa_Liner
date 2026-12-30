<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="agentExpenseTypeForm">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="form-group">
						<label class="col-md-5 control-label">Agent <span
							style="color: red;">*</span></label>
						<div class="col-md-3">
							<selectivity list="agentList" property="agentExpenseType.agentId" ng-model="agentExpenseType.agentId" 
							friendly-name="Agent" name="Agent" validation="required" form-name="agentExpenseTypeForm"></selectivity>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-5 control-label">Expense Type </label>
						<div class="col-md-3">
							<ui-select multiple ng-model="agentExpenseType.expenseTypeIds" style="width: 100%;">
					           <ui-select-match placeholder="Select..." >{{$item.text}}</ui-select-match>
					           <ui-select-choices
					             repeat="exp.id as exp in expenseTypeList | filter:$select.search">{{exp.text}}</ui-select-choices>
				           </ui-select>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-md-12">
						<div class="col-md-offset-5">
							<button class="btn btn-success" ng-if="!isEdit" ng-click="save(agentExpenseTypeForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="isEdit" ng-click="update(agentExpenseTypeForm)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-primary" ng-click="reset()">
								<i class="fa fa-repeat"></i> Reset
							</button>
							<button class="btn btn-danger" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
