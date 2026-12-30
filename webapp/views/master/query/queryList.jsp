
<style>

 div#jqgrid {

overflow: scroll;
    width: 90%;
    margin: 5%;

}  


.button-class{

text-align: center !important;

}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="" >
    <div class="row">
     <div class="form-group ">
		<label class="col-md-2 control-label" style="padding-left: 170px;"><b>Query</b> 
			<span style="color: red"></span></label>
				<div class="col-md-8">
					<textarea  type="text" class="form-control input-sm"  name="remarks" 
						  class="custom-scroll width_300 resize-none" rows="5" columns="5"
						   ng-model="queryEditor.querycheck">
					</textarea>
				</div>
	 </div>
	 
     
     
    </div>
    
       <div class="row button-class">
       
       
	 		<button  type="button" class="btn btn-success"  ng-click="save()">
	            <i class="fa fa-search" type="button"></i>View Report
			 </button>
				            
		<!-- 		           
        <button   type="button"class="btn btn-primary" data-ng-click="exportExcel()">
		     <i class="fa fa-file-excel-o" type="button"></i>Export Excel <a id="queryExport" stype="display:none"
					href="filePath/Query.xls" download="Query.xls"></a>
		 </button> -->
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
 </div>

 				

</div>




