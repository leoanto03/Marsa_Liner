<div class="wrapper-md">
 <div class="panel panel-default panel-default-form"  st-table="displayedCollection" st-safe-src="rowCollection">
 <div class="panel-heading panel-heading-form font-bold">
  <%@include file="/views/layout/panel-header.jsp"%>
   </div>
 
   <div class="panel-body" >
    <div class="row" style="border:0px solid Red" >
    
     <div class=" col-sm-12 col-md-12 col-lg-12" style="border:0px solid Red">
     
      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-2" style="border:0px solid Red; text-align:right">
        <label class="control-label" style="border:0px solid Red; text-align:right"> MMR Number </label>  </div>
        <div style="float:left;margin-top:1px;">  {{competitorPerformance.mmrId}}  </div>
       </div>
       </div>
       
       <div class=" col-sm-12 col-md-12 col-lg-12" style="border:0px solid Red">
         <div class="form-group" style="border:0px solid Red">
      <div class="col-md-2" style="border:0px solid Red; text-align:right">
        <label class="control-label" style="border:0px solid Red; text-align:right"> Header Dtl. </label>  </div>
        <div style="float:left;margin-top:1px;">  {{competitorPerformance.title}}  </div>
       </div>
      
      </div> 
       
    
     <div class="col-sm-12 col-md-12 col-lg-12" style="border:0px solid Red">
     <div class="col-sm-12 col-md-6 col-lg-6" style="border:0px solid green">

      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right; clear:both" >
        <label class="control-label" style="border:0px solid Red; text-align:right">  Customer </label> </div>
         <div style="float:left;margin-top:0px;">  {{competitorPerformance.mloName}}				 
			</div>
	       </div>
	       
	   
	   <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	   <label class="control-label" style="border:0px solid Red; text-align:right"> Month </label> </div>
	    <div style="float:left;margin-top:1px;">  {{competitorPerformance.mmrMonth}} </div>	
	   </div>
	   
	   
	  <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	   <label class="control-label" style="border:0px solid Red; text-align:right"> Total Jv </label>  </div>
	   <div style="float:left;margin-top:1px;"> {{competitorPerformance.totalJv}} </div>
	       </div>
	       
	          <!-- Payment Terms -->  
	   <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	    <label class="control-label" style="border:0px solid Red; text-align:right">   JV Share </label></div>
	         <div style="float:left;margin-top:1px;"> {{competitorPerformance.jvShare}} </div>
	       </div>
	     
      </div>
      
     		  
     <div class="col-sm-12 col-md-6 col-lg-6" style="border:0px solid green">

      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right; clear:both" >
        <label class="control-label" style="border:0px solid Red; text-align:right">  Sector </label> </div>
         <div style="float:left;margin-top:0px;">  {{competitorPerformance.pol}}  -  {{competitorPerformance.pod}}			 
			</div>
	       </div>
	       
	   
	   <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	   <label class="control-label" style="border:0px solid Red; text-align:right"> Year </label> </div>
	    <div style="float:left;margin-top:1px;">  {{competitorPerformance.mmrYear}} </div>	
	   </div>
	   
	   
	  <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	   <label class="control-label" style="border:0px solid Red; text-align:right"> Non Total Jv </label>  </div>
	   <div style="float:left;margin-top:1px;"> {{competitorPerformance.nonJv}} </div>
	       </div>
	       
	         
	   <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right;clear:both">
	    <label class="control-label" style="border:0px solid Red; text-align:right">   MARSALINER Share </label></div>
	         <div style="float:left;margin-top:1px;"> {{competitorPerformance.ssfShare}} </div>
	       </div>
	     
      </div>
    </div>
    </div>
    
     <div class="row" style="border:0px solid Red" >
     <div class="table-responsive " style="border:0px solid red">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
         <th  st-sort="item">Slot A/C</th>
       <th  st-sort="product">ETY</th>
      <th  st-sort="packing">LDN</th>
      <th  st-sort="orderQty">Total</th>
     </thead>
      <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in competitorPerformance.dtlList" class="lpo_cls">
         <td class="sorting width_15">{{objItem.slotCode}}</td>
          <td class="sorting width_28">{{objItem.ety}}</td>
           <td class="sorting width_13">{{objItem.ldn}}</td>
             <td class="sorting width_15">{{objItem.total}}</td>
       </tr>
       </tbody>
    </table>
    <div class="col-md-12"><label class="margin-left-77"> Total   :  <span class = "padding-left-10"> {{competitorPerformance.fullTotal}} </span></label> </div>
    

 </div>
  </div> 
  </div>   
  
   <div class="text-center">
  <button class="btn btn-Info" ng-click="cancel()" type="button">    Close  </button>
    </div>
       
  
   </div>
    </div>
