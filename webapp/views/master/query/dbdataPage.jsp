
<style>
div#jqgrid {
	overflow: scroll;
	width: 100%;
	margin: 0%;
}

.button-class {
	text-align: center !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="">
				<div class="row">
					<!--    <div class="form-group ">
		<label class="col-md-2 control-label" style="padding-left: 170px;"><b>Query</b> 
			<span style="color: red"></span></label>
				<div class="col-md-8">
					<textarea  type="text" class="form-control input-sm"  name="remarks" 
						  class="custom-scroll width_300 resize-none" rows="5" columns="5"
						   ng-model="queryEditor.querycheck">
					</textarea>
				</div>
	 </div> -->
					<div class="panel-body">
						<div class=" col-md-4 ">

							<div class="form-group">
								<label class="col-md-4 control-label">Schema Type</label>
								<div class="col-md-6">
									<!-- <select class="form-control input-sm"
										ng-model="dbdata.schematype"
										ng-options="yr.id as yr.text for yr in schematypeList"
										name="schematype" friendly-name="schema type"
										validation="required">
										<option value="public">public</option>
									</select> -->
									<selectivity list="schematypeList" property="dbdata.schematype"
										id="schematype"></selectivity>
								</div>

							</div>



						</div>


						<div class=" col-md-4 ">

							<div class="form-group">
								<label class="col-md-4 control-label"> Type (Table /
									View / Function) </label>
								<div class="col-md-6">
									<!-- 	<select class="form-control input-sm"
										ng-model="dbdata.tabletype"
										ng-options="yr.id as yr.text for yr in typeList"
										name="tabletype" friendly-name="table type"
										validation="required">
									</select> -->
									<selectivity list="typeList" property="dbdata.tabletype"
										id="tabletype"></selectivity>
								</div>
							</div>



						</div>

						<div class=" col-md-4 ">
							<div class="form-group">
								<label class="col-md-3 control-label"
									ng-if="dbdata.tabletype=='BASE TABLE'">Table List</label> <label
									class="col-md-3 control-label" ng-if="dbdata.tabletype=='VIEW'">View
									List</label> <label class="col-md-3 control-label"
									ng-if="dbdata.tabletype=='FUNCTION'">Function List</label>
								<div class="col-md-6">
									<selectivity list="tableList" property="dbdata.table"
										id="table"></selectivity>
								</div>
							</div>
						</div>
					</div>

				</div>

				<div class="row button-class">


					<button type="button" class="btn btn-success" ng-click="save()">
						<i class="fa fa-search" type="button"></i>View Report
					</button>

				</div>
			</form>
		</div>


		<div class="row">
			<div class="col-md-12 table-class">
				<div id="jqgrid">
					<table id="queryEditorGrid"></table>
					<div id="queryEditorPage"></div>
				</div>
			</div>
		</div>
		<br> <br>
		<div class="row">
			<div class="col-md-12 table-class">
				<div class="form-group ">
					<label class="col-md-2 control-label" style="padding-left: 170px;"><b>Script</b>
						<span style="color: red"></span></label>
					<div class="col-md-8">
						<textarea type="text" class="form-control input-sm" name="remarks"
							class="custom-scroll width_300 resize-none" rows="5" columns="5"
							ng-model="dbdata.querycheck">
					</textarea>
					</div>
				</div>
			</div>
		</div>
	</div>



</div>




